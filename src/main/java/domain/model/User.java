package domain.model;

import lombok.*;
import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    private Long id;
    private String document;
    private String fullName;
    private String email;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
