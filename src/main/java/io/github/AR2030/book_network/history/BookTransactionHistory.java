package io.github.AR2030.book_network.history;

import io.github.AR2030.book_network.book.Book;
import io.github.AR2030.book_network.book.LoanStatus;
import io.github.AR2030.book_network.common.BaseEntity;
import io.github.AR2030.book_network.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class BookTransactionHistory extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    @Enumerated(EnumType.STRING)
    private LoanStatus status; // Lifecycle state of the loan

    @PrePersist
    public void prePersist() {
        if (status == null) {
            status = LoanStatus.BORROWED;
        }
    }

    @PostLoad
    public void postLoad() {
        if (status == null) {
            status = LoanStatus.BORROWED; // backward compatibility for pre-migration rows
        }
    }
}