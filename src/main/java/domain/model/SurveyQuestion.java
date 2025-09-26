package domain.model;

import domain.enums.QuestionType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SurveyQuestion {
    private Long id;
    private Long surveyId;
    private QuestionType type;     // RATING | TEXT
    private String title;
    private String description;    // escala 1..5, ayudas
    private boolean required;
    private Integer displayOrder;
    private Integer minValue;      // RATING
    private Integer maxValue;      // RATING
}
