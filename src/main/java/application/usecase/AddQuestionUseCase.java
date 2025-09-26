package application.usecase;

import application.dto.QuestionDTO;
import application.dto.request.CreateQuestionRequest;
import domain.enums.QuestionType;
import infrastructure.persistence.entity.SurveyQuestionEntity;
import infrastructure.persistence.repository.SurveyQuestionRepository;
import infrastructure.persistence.repository.SurveyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

@ApplicationScoped
public class AddQuestionUseCase {

    @Inject SurveyRepository surveyRepo;
    @Inject SurveyQuestionRepository questionRepo;

    @Transactional
    public QuestionDTO execute(Long surveyId, CreateQuestionRequest qreq) {
        // Asegura que la encuesta exista (si no, 404)
        surveyRepo.findByIdOptional(surveyId).orElseThrow(NotFoundException::new);

        Integer displayOrder = (qreq.getDisplayOrder() == null) ? 0 : qreq.getDisplayOrder();

        Integer minValue = null;
        Integer maxValue = null;
        if (qreq.getType() == QuestionType.RATING) {
            minValue = (qreq.getMinValue() == null) ? 1 : qreq.getMinValue();
            maxValue = (qreq.getMaxValue() == null) ? 5 : qreq.getMaxValue();
        }

        var q = SurveyQuestionEntity.builder()
                .surveyId(surveyId)
                .qType(qreq.getType())
                .title(qreq.getTitle())
                .description(qreq.getDescription())
                .required(qreq.isRequired())
                .displayOrder(displayOrder)
                .minValue(minValue)
                .maxValue(maxValue)
                .build();

        questionRepo.persist(q);

        return toDTO(q);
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

