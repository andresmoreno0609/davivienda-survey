package infrastructure.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.OffsetDateTime;

@Entity
@Table(
        name = "response_answers",
        catalog = "davivienda-survey",
        uniqueConstraints = @UniqueConstraint(name = "uk_one_answer_per_question", columnNames = {"response_id","question_id"})
)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ResponseAnswerEntity extends PanacheEntityBase {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "response_id", nullable = false)
    private Long responseId;

    @Column(name = "question_id", nullable = false)
    private Long questionId;

    // RATING (1..5)
    @Column(name = "value_number")
    private Integer valueNumber;

    // Guardamos SIEMPRE el texto equivalente (o el texto libre si es TEXT)
    @Lob @Column(name = "value_text")
    private String valueText;

    @CreationTimestamp @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @UpdateTimestamp @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}
