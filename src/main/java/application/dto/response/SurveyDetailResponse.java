package application.dto.response;

import application.dto.QuestionDTO;
import domain.enums.SurveyVisibility;
import lombok.*;

import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SurveyDetailResponse {
    private Long id;
    private String title;
    private SurveyVisibility visibility;
    private String accessCode;
    private String internalCode;
    private List<QuestionDTO> questions;
}
