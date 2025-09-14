package io.github.AR2030.book_network.feedback;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FeedbackResponse {

    private Integer id;
    private Double note;
    private String comment;
    private boolean ownFeedback;
    private String createdBy;
    private LocalDateTime createdDate;
}