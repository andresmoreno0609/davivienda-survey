package domain.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseAnswer {
    private Long id;
    private Long responseId;
    private Long questionId;
    private Integer valueNumber; // 1..5 para RATING
    private String valueText;    // snapshot del label o texto libre
}
