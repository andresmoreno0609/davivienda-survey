package application.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AnswerDTO {
    @NotNull
    private Long questionId;

    // Para RATING
    private Integer valueNumber;

    // Guardamos SIEMPRE texto (rating label o texto libre)
    private String valueText;
}
