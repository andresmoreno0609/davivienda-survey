package application.dto;

import domain.enums.QuestionType;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class QuestionDTO {
    private Long id;
    private QuestionType type;
    private String title;
    private String description;
    private boolean required;
    private Integer displayOrder;
    private Integer minValue;
    private Integer maxValue;
}
