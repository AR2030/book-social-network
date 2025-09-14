package io.github.AR2030.book_network.book;

import io.github.AR2030.book_network.common.BaseEntity;
import io.github.AR2030.book_network.feedback.Feedback;
import io.github.AR2030.book_network.history.BookTransactionHistory;
import io.github.AR2030.book_network.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Book extends BaseEntity {

    private String title;
    private String authorName;
    private String isbn;
    private String synopsis;
    private String bookCover;
    private boolean archived;
    private boolean shareable;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    @OneToMany(mappedBy = "book")
    private List<Feedback> feedbacks;

    @OneToMany(mappedBy = "book")
    private List<BookTransactionHistory> histories;

    @Transient
    public double getAverageRate() {
        if (feedbacks == null || feedbacks.isEmpty()) {
            return 0.0;
        }
        var averageRating = this.feedbacks.stream()
                .mapToDouble(Feedback::getNote)
                .average()
                .orElse(0.0);
        double roundedAverageRating = Math.round(averageRating * 10.0) / 10.0;

        return roundedAverageRating;
    }
}