package io.github.AR2030.book_network.feedback;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record FeedbackRequest(
        @NotNull(message = "note is required")
        @Min(value = 0, message = "note must be >= 0")
        @Max(value = 5, message = "note must be <= 5")
        Double note,
        @NotBlank(message = "comment must not be blank")
        String comment,
        @NotNull(message = "bookId is required")
        Integer bookId
) {
}
