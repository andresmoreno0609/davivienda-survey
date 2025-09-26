package application.dto.request;

import domain.enums.QuestionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateQuestionRequest {
    @NotNull
    private QuestionType type; // RATING | TEXT

    @NotBlank
    @Size(max = 300)
    private String title;

    @Size(max = 300)
    private String description; // escala 1..5, ayudas, etc.

    private boolean required;
    private Integer displayOrder;

    // solo para RATING
    private Integer minValue; // ej 1
    private Integer maxValue; // ej 5
}
