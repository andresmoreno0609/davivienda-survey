package application.usecase;

import application.dto.QuestionDTO;
import application.dto.response.SurveyDetailResponse;
import infrastructure.persistence.entity.SurveyQuestionEntity;
import infrastructure.persistence.repository.SurveyQuestionRepository;
import infrastructure.persistence.repository.SurveyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;

import java.util.List;

@ApplicationScoped
public class GetSurveyUseCase {

    @Inject SurveyRepository surveyRepo;
    @Inject SurveyQuestionRepository questionRepo;

    public SurveyDetailResponse execute(Long id){
        var s = surveyRepo.findByIdOptional(id).orElseThrow(NotFoundException::new);
        List<SurveyQuestionEntity> questions = questionRepo.findBySurveyOrdered(id);

        return SurveyDetailResponse.builder()
                .id(s.getId())
                .title(s.getTitle())
                .visibility(s.getVisibility())
                .accessCode(s.getAccessCode())
                .internalCode(s.getInternalCode())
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

