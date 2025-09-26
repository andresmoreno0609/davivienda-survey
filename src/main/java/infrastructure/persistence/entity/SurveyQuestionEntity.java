package infrastructure.persistence.entity;

import domain.enums.QuestionType;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.OffsetDateTime;

@Entity
@Table(name = "survey_questions", catalog = "davivienda-survey")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SurveyQuestionEntity extends PanacheEntityBase {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "survey_id", nullable = false)
    private Long surveyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "q_type", nullable = false, length = 10)
    private QuestionType qType;

    @Column(nullable = false, length = 300)
    private String title;

    @Column(name = "description", length = 300)
    private String description; // p.ej. "1=Muy insatisfecho ... 5=Muy satisfecho"

    @Column(name = "is_required", nullable = false)
    private boolean required = false;

    @Column(name = "display_order", nullable = false)
    private Integer displayOrder = 0;

    @Column(name = "min_value")
    private Integer minValue; // para RATING (1)

    @Column(name = "max_value")
    private Integer maxValue; // para RATING (5)

    @CreationTimestamp @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @UpdateTimestamp @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}
