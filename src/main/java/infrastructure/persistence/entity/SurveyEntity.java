package infrastructure.persistence.entity;

import domain.enums.SurveyVisibility;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.OffsetDateTime;

@Entity
@Table(name = "surveys", catalog = "davivienda-survey")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SurveyEntity extends PanacheEntityBase {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private SurveyVisibility visibility = SurveyVisibility.PUBLIC;

    @Column(name = "access_code", length = 32, unique = true)
    private String accessCode;

    @Column(name = "internal_code", length = 64, unique = true)
    private String internalCode;

    @CreationTimestamp @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @UpdateTimestamp @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}
