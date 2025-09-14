package io.github.AR2030.book_network.history;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BookTransactionHistoryRepository extends JpaRepository<BookTransactionHistory, Integer> {

    @Query("""
            SELECT
            (COUNT (*) > 0) AS isBorrowed
            FROM BookTransactionHistory bookTransactionHistory
            WHERE bookTransactionHistory.user.email = :userId
            AND bookTransactionHistory.book.id = :bookId
            AND bookTransactionHistory.status IN (io.github.AR2030.book_network.book.LoanStatus.BORROWED,
                                                  io.github.AR2030.book_network.book.LoanStatus.RETURN_REQUESTED)
            """)
    boolean isAlreadyBorrowedByUser(@Param("bookId") Integer bookId, @Param("userId") String userId);

    @Query("""
            SELECT
            (COUNT (*) > 0) AS isBorrowed
            FROM BookTransactionHistory bookTransactionHistory
            WHERE bookTransactionHistory.book.id = :bookId
            AND bookTransactionHistory.status IN (io.github.AR2030.book_network.book.LoanStatus.BORROWED,
                                                  io.github.AR2030.book_network.book.LoanStatus.RETURN_REQUESTED)
            """)
    boolean isAlreadyBorrowed(@Param("bookId") Integer bookId);

    @Query("""
            SELECT transaction
            FROM BookTransactionHistory  transaction
            WHERE transaction.user.email = :userId
            AND transaction.book.id = :bookId
            """)
    Optional<BookTransactionHistory> findByBookIdAndUserId(@Param("bookId") Integer bookId, @Param("userId") String userId);

    @Query("""
            SELECT transaction
            FROM BookTransactionHistory  transaction
            WHERE transaction.book.createdBy = :userId
            AND transaction.book.id = :bookId
            """)
    Optional<BookTransactionHistory> findByBookIdAndOwnerId(@Param("bookId") Integer bookId, @Param("userId") String userId);

    @Query("""
            SELECT history
            FROM BookTransactionHistory history
            WHERE history.user.email = :userId
            AND history.status IN (io.github.AR2030.book_network.book.LoanStatus.BORROWED)
            """)
    Page<BookTransactionHistory> findAllBorrowedBooks(Pageable pageable, String  userId);
    @Query("""
            SELECT history
            FROM BookTransactionHistory history
            WHERE history.book.createdBy = :userId
            AND history.status IN (io.github.AR2030.book_network.book.LoanStatus.RETURNED)
            """)
    Page<BookTransactionHistory> findAllReturnedBooks(Pageable pageable, String userId);
}