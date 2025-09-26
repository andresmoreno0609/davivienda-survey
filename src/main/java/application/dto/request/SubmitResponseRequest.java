package application.dto.request;

import application.dto.AnswerDTO;
import application.dto.RespondentDTO;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmitResponseRequest {
    @NotNull
    private RespondentDTO user;

    @NotEmpty
    private List<AnswerDTO> answers;
}
