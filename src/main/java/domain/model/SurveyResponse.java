package domain.model;

import lombok.*;
import java.time.OffsetDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SurveyResponse {
    private Long id;
    private Long surveyId;
    private Long userId;
    private OffsetDateTime submittedAt;
}