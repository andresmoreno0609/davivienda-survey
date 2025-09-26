package application.usecase;

import application.dto.QuestionDTO;
import application.dto.request.CreateSurveyRequest;
import application.dto.response.SurveyDetailResponse;
import domain.enums.QuestionType;
import infrastructure.persistence.entity.SurveyEntity;
import infrastructure.persistence.entity.SurveyQuestionEntity;
import infrastructure.persistence.repository.SurveyQuestionRepository;
import infrastructure.persistence.repository.SurveyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class CreateSurveyUseCase {

    @Inject SurveyRepository surveyRepo;
    @Inject SurveyQuestionRepository questionRepo;

    @Transactional
    public SurveyDetailResponse execute(CreateSurveyRequest req) {
        // 1) crear encuesta
        var survey = SurveyEntity.builder()
                .title(req.getTitle())
                .visibility(req.getVisibility())
                .accessCode(req.getAccessCode())
                .internalCode(req.getInternalCode())
                .build();
        surveyRepo.persist(survey);

        // 2) crear preguntas (si llegan)
        if (req.getQuestions() != null) {
            for (var qreq : req.getQuestions()) {
                var q = SurveyQuestionEntity.builder()
                        .surveyId(survey.getId())
                        .qType(qreq.getType())
                        .title(qreq.getTitle())
                        .description(qreq.getDescription())
                        .required(qreq.isRequired())
                        .displayOrder(qreq.getDisplayOrder() == null ? 0 : qreq.getDisplayOrder())
                        .minValue(qreq.getType() == QuestionType.RATING
                                ? (qreq.getMinValue() == null ? 1 : qreq.getMinValue()) : null)
                        .maxValue(qreq.getType() == QuestionType.RATING
                                ? (qreq.getMaxValue() == null ? 5 : qreq.getMaxValue()) : null)
                        .build();
                questionRepo.persist(q);
            }
        }

        // 3) armar respuesta con preguntas ordenadas
        List<SurveyQuestionEntity> questions = questionRepo.findBySurveyOrdered(survey.getId());
        return SurveyDetailResponse.builder()
                .id(survey.getId())
                .title(survey.getTitle())
                .visibility(survey.getVisibility())
                .accessCode(survey.getAccessCode())
                .internalCode(survey.getInternalCode())
                .questions(questions.stream().map(this::toDTO).toList())
                .build();
    }

    private QuestionDTO toDTO(SurveyQuestionEntity q){
        return QuestionDTO.builder()
                .id(q.getId())
                .type(q.getQType())
                .title(q.getTitle())
                .description(q.getDescription())
                .required(q.isRequired())
                .displayOrder(q.getDisplayOrder())
                .minValue(q.getMinValue())
                .maxValue(q.getMaxValue())
                .build();
    }
}
