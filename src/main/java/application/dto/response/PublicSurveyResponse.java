package application.dto.response;

import application.dto.QuestionDTO;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PublicSurveyResponse {
    private Long id;
    private String title;
    private List<QuestionDTO> questions;
}
