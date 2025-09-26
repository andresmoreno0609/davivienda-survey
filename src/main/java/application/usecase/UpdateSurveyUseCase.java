package application.usecase;

import application.dto.QuestionDTO;
import application.dto.response.SurveyDetailResponse;
import domain.enums.SurveyVisibility;
import infrastructure.persistence.entity.SurveyQuestionEntity;
import infrastructure.persistence.repository.SurveyQuestionRepository;
import infrastructure.persistence.repository.SurveyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.*;
import java.util.stream.Collectors;

@ApplicationScoped
public class UpdateSurveyUseCase {

    @Inject SurveyRepository surveyRepo;
    @Inject SurveyQuestionRepository questionRepo;

    @Transactional
    public SurveyDetailResponse execute(Long id, Map<String, Object> body) {
        var s = surveyRepo.findByIdOptional(id).orElseThrow(NotFoundException::new);

        if (body != null) {
            if (body.containsKey("title")) {
                s.setTitle(Objects.toString(body.get("title"), s.getTitle()));
            }
            if (body.containsKey("visibility")) {
                var vis = SurveyVisibility.valueOf(Objects.toString(body.get("visibility")));
                s.setVisibility(vis);
            }

            // Reglas de códigos según visibilidad
            if (s.getVisibility() == SurveyVisibility.PUBLIC) {
                if (body.containsKey("accessCode")) {
                    s.setAccessCode(Objects.toString(body.get("accessCode"), null));
                }
                if (s.getAccessCode() == null || s.getAccessCode().isBlank()) {
                    s.setAccessCode(UUID.randomUUID().toString().substring(0, 8));
                }
                s.setInternalCode(null);
            } else { // PRIVATE
                if (body.containsKey("internalCode")) {
                    s.setInternalCode(Objects.toString(body.get("internalCode"), null));
                }
                if (s.getInternalCode() == null || s.getInternalCode().isBlank()) {
                    s.setInternalCode("DV-" + UUID.randomUUID().toString().substring(0, 8));
                }
                s.setAccessCode(null);
            }
        }

        var questions = questionRepo.findBySurveyOrdered(id);
        return SurveyDetailResponse.builder()
                .id(s.getId())
                .title(s.getTitle())
                .visibility(s.getVisibility())
                .accessCode(s.getAccessCode())
                .internalCode(s.getInternalCode())
                .questions(questions.stream().map(this::toDTO).collect(Collectors.toList()))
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
