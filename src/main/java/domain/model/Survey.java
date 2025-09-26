package domain.model;

import domain.enums.SurveyVisibility;
import lombok.*;
import java.time.OffsetDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Survey {
    private Long id;
    private String title;
    private SurveyVisibility visibility;
    private String accessCode;
    private String internalCode;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private List<SurveyQuestion> questions;
}
