package io.github.AR2030.book_network.feedback;

import io.github.AR2030.book_network.book.Book;
import org.springframework.stereotype.Service;

@Service
public class FeedbackMapper {
    public Feedback toFeedback(FeedbackRequest request, Book book) {
        return Feedback.builder()
                .note(request.note())
                .comment(request.comment())
                .book(book)
                .build();
    }

    public FeedbackResponse toFeedbackResponse(Feedback feedback, String currentUserEmail) {
        return FeedbackResponse.builder()
                .id(feedback.getId())
                .note(feedback.getNote())
                .comment(feedback.getComment())
                .ownFeedback(feedback.getCreatedBy() != null && feedback.getCreatedBy().equals(currentUserEmail))
                .createdBy(feedback.getCreatedBy())
                .createdDate(feedback.getCreatedDate())
                .build();
    }
}