package application.dto.request;

import domain.enums.SurveyVisibility;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CreateSurveyRequest {
    @NotBlank @Size(max = 200)
    private String title;

    @NotNull
    private SurveyVisibility visibility; // PUBLIC | PRIVATE

    private String accessCode;   // opcional si PUBLIC
    private String internalCode; // opcional si PRIVATE

    @Size(max = 100)
    private List<CreateQuestionRequest> questions;
}
