package application.usecase;

import application.dto.QuestionDTO;
import application.dto.response.PublicSurveyResponse;
import infrastructure.persistence.entity.SurveyQuestionEntity;
import infrastructure.persistence.repository.SurveyQuestionRepository;
import infrastructure.persistence.repository.SurveyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;

import java.util.List;

@ApplicationScoped
public class OpenPublicSurveyUseCase {

    @Inject SurveyRepository surveyRepo;
    @Inject SurveyQuestionRepository questionRepo;

    public PublicSurveyResponse execute(Long id){
        var s = surveyRepo.findByIdOptional(id).orElseThrow(NotFoundException::new);

        // Si quisieras restringir a PUBLIC únicamente:
        // if (s.getVisibility() != SurveyVisibility.PUBLIC) throw new NotFoundException();

        List<SurveyQuestionEntity> qList = questionRepo.findBySurveyOrdered(id);

        return PublicSurveyResponse.builder()
                .id(s.getId())
                .title(s.getTitle())
                .questions(qList.stream().map(this::toDTO).toList())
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
