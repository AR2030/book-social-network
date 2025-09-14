package io.github.AR2030.book_network.feedback;


import io.github.AR2030.book_network.Exception.OperationNotPermittedException;
import io.github.AR2030.book_network.book.Book;
import io.github.AR2030.book_network.book.BookRepository;
import io.github.AR2030.book_network.common.PageResponse;
import io.github.AR2030.book_network.user.User;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedBackRepository feedBackRepository;
    private final BookRepository bookRepository;
    private final FeedbackMapper feedbackMapper;

    public Integer save(FeedbackRequest request, Authentication connectedUser) {
        Book book = bookRepository.findById(request.bookId())
                .orElseThrow(() -> new EntityNotFoundException("No book found with ID:: " + request.bookId()));
        if (book.isArchived() || !book.isShareable()) {
            throw new OperationNotPermittedException("You cannot give a feedback for and archived or not shareable book");
        }
        if (Objects.equals(book.getCreatedBy(), connectedUser.getName())) {
            throw new OperationNotPermittedException("You cannot give feedback to your own book");
        }
        // Update existing feedback instead of preventing duplicate
        Optional<Feedback> existing = feedBackRepository.findByBook_IdAndCreatedBy(book.getId(), connectedUser.getName());
        if (existing.isPresent()) {
            Feedback toUpdate = existing.get();
            // update fields (adjust setters to actual entity fields)
            toUpdate.setComment(request.comment());
            toUpdate.setNote(request.note());
            return feedBackRepository.save(toUpdate).getId();
        }
        Feedback feedback = feedbackMapper.toFeedback(request, book);
        return feedBackRepository.save(feedback).getId();
    }

    @Transactional(readOnly = true)
    public PageResponse<FeedbackResponse> findAllFeedbacksByBook(Integer bookId, int page, int size, Authentication connectedUser) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdDate"));
        User user = ((User) connectedUser.getPrincipal());
        Page<Feedback> feedbacks = feedBackRepository.findAllByBookId(bookId, pageable);
        List<FeedbackResponse> feedbackResponses = feedbacks.stream()
                .map(f -> feedbackMapper.toFeedbackResponse(f, user.getEmail()))
                .toList();
        return new PageResponse<>(
                feedbackResponses,
                feedbacks.getNumber(),
                feedbacks.getSize(),
                feedbacks.getTotalElements(),
                feedbacks.getTotalPages(),
                feedbacks.isFirst(),
                feedbacks.isLast()
        );

    }
}