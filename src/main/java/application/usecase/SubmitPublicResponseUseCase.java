package application.usecase;

import application.dto.request.SubmitResponseRequest;
import application.dto.response.SubmitResponseResult;
import application.util.RatingLabelResolver;
import domain.enums.QuestionType;
import infrastructure.persistence.entity.ResponseAnswerEntity;
import infrastructure.persistence.entity.SurveyResponseEntity;
import infrastructure.persistence.entity.UserEntity;
import infrastructure.persistence.repository.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

@ApplicationScoped
public class SubmitPublicResponseUseCase {

    @Inject SurveyRepository surveyRepo;
    @Inject SurveyQuestionRepository questionRepo;
    @Inject UserRepository userRepo;
    @Inject SurveyResponseRepository responseRepo;
    @Inject ResponseAnswerRepository answerRepo;

    @Transactional
    public SubmitResponseResult execute(Long surveyId, SubmitResponseRequest req) {
        // (opcional) validar que la encuesta exista
        surveyRepo.findByIdOptional(surveyId).orElseThrow(NotFoundException::new);

        // 1) Upsert de usuario por email/document
        var user = userRepo.findByEmail(req.getUser().getEmail())
                .or(() -> userRepo.findByDocument(req.getUser().getDocument()))
                .orElseGet(() -> {
                    var u = UserEntity.builder()
                            .document(req.getUser().getDocument())
                            .fullName(req.getUser().getFullName())
                            .email(req.getUser().getEmail())
                            .build();
                    userRepo.persist(u);
                    return u;
                });

        // 2) Crear/obtener SurveyResponse (único por survey+user)
        var resp = responseRepo.findBySurveyAndUser(surveyId, user.getId())
                .orElseGet(() -> {
                    var r = SurveyResponseEntity.builder()
                            .surveyId(surveyId).userId(user.getId()).build();
                    responseRepo.persist(r);
                    return r;
                });

        // 3) Validar y persistir respuestas (1 por pregunta)
        for (var a : req.getAnswers()){
            var q = questionRepo.findByIdOptional(a.getQuestionId())
                    .orElseThrow(NotFoundException::new);
            if (!q.getSurveyId().equals(surveyId))
                throw new BadRequestException("Pregunta no pertenece a la encuesta");

            Integer num = null;
            String text = a.getValueText();

            if (q.getQType() == QuestionType.RATING) {
                if (a.getValueNumber() == null)
                    throw new BadRequestException("valueNumber requerido para RATING");
                var min = q.getMinValue() == null ? 1 : q.getMinValue();
                var max = q.getMaxValue() == null ? 5 : q.getMaxValue();
                if (a.getValueNumber() < min || a.getValueNumber() > max)
                    throw new BadRequestException("valueNumber fuera de rango");
                num = a.getValueNumber();
                // snapshot del texto
                text = RatingLabelResolver.resolveLabel(q, num);
            } else {
                if (q.isRequired() && (text == null || text.isBlank()))
                    throw new BadRequestException("valueText requerido para TEXT");
            }

            var existing = answerRepo.find("responseId = ?1 AND questionId = ?2", resp.getId(), q.getId())
                    .firstResultOptional();
            if (existing.isPresent()) {
                var ans = existing.get();
                ans.setValueNumber(num);
                ans.setValueText(text);
            } else {
                var ans = ResponseAnswerEntity.builder()
                        .responseId(resp.getId())
                        .questionId(q.getId())
                        .valueNumber(num)
                        .valueText(text)
                        .build();
                answerRepo.persist(ans);
            }
        }

        // (opcional) marcar submittedAt aquí si quieres cerrar la respuesta

        return new SubmitResponseResult(resp.getId());
    }
}
