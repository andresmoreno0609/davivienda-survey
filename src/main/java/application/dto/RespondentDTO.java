package application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RespondentDTO {
    @NotBlank
    @Size(max=40)
    private String document;
    @NotBlank @Size(max=150)
    private String fullName;
    @Email
    @NotBlank @Size(max=150)
    private String email;
}
