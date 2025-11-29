package com.example.mugisha_pacifique.repository;

import com.example.mugisha_pacifique.model.Book;
import com.example.mugisha_pacifique.model.BorrowTransaction;
import com.example.mugisha_pacifique.model.BorrowTransaction.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BorrowTransactionRepository extends JpaRepository<BorrowTransaction, Long> {
    
    // Find all transactions for a specific book
    List<BorrowTransaction> findByBook(Book book);
    
    // Find all pending transactions for a specific book
    List<BorrowTransaction> findByBookAndStatus(Book book, TransactionStatus status);
    
    // Find the latest transaction for a book
    Optional<BorrowTransaction> findTopByBookOrderByBorrowDateDesc(Book book);
}