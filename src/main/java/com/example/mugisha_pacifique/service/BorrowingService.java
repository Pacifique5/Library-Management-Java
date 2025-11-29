package com.example.mugisha_pacifique.service;

import com.example.mugisha_pacifique.model.Book;
import com.example.mugisha_pacifique.model.BorrowTransaction;
import com.example.mugisha_pacifique.repository.BorrowTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BorrowingService {
    
    private final BorrowTransactionRepository borrowTransactionRepository;
    private final BookService bookService;
    
    @Autowired
    public BorrowingService(BorrowTransactionRepository borrowTransactionRepository, BookService bookService) {
        this.borrowTransactionRepository = borrowTransactionRepository;
        this.bookService = bookService;
    }
    
    /**
     * Borrow a book
     * 
     * @param isbn The book ISBN
     * @param borrowerName The name of the borrower
     * @param borrowDate The date of borrowing
     * @return The created borrow transaction
     * @throws IllegalArgumentException if the book is not available
     */
    @Transactional
    public BorrowTransaction borrowBook(String isbn, String borrowerName, LocalDateTime borrowDate) {
        // Check if the book is available
        if (!bookService.isBookAvailable(isbn)) {
            throw new IllegalArgumentException("Book with ISBN " + isbn + " is not available for borrowing");
        }
        
        // Get the book
        Book book = bookService.getBookByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ISBN: " + isbn));
        
        // Create a new borrow transaction
        BorrowTransaction transaction = new BorrowTransaction(book, borrowerName, borrowDate);
        
        // Update book availability status
        bookService.updateBookAvailability(isbn, Book.AvailabilityStatus.BORROWED);
        
        // Save and return the transaction
        return borrowTransactionRepository.save(transaction);
    }
    
    /**
     * Return a book
     * 
     * @param transactionId The transaction ID
     * @param returnDate The date of return
     * @return The updated borrow transaction
     * @throws IllegalArgumentException if the transaction is not found or already returned
     */
    @Transactional
    public BorrowTransaction returnBook(Long transactionId, LocalDateTime returnDate) {
        // Find the transaction
        BorrowTransaction transaction = borrowTransactionRepository.findById(transactionId)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found with id: " + transactionId));
        
        // Check if the book is already returned
        if (transaction.getStatus() == BorrowTransaction.TransactionStatus.RETURNED) {
            throw new IllegalArgumentException("Book already returned for transaction: " + transactionId);
        }
        
        // Update transaction status and return date
        transaction.setStatus(BorrowTransaction.TransactionStatus.RETURNED);
        transaction.setReturnDate(returnDate);
        
        // Update book availability status
        bookService.updateBookAvailability(transaction.getBook().getIsbn(), Book.AvailabilityStatus.AVAILABLE);
        
        // Save and return the updated transaction
        return borrowTransactionRepository.save(transaction);
    }
    
    /**
     * Get all transactions
     * 
     * @return List of all transactions
     */
    public List<BorrowTransaction> getAllTransactions() {
        return borrowTransactionRepository.findAll();
    }
    
    /**
     * Get a transaction by its ID
     * 
     * @param id The transaction ID
     * @return The transaction if found, empty otherwise
     */
    public Optional<BorrowTransaction> getTransactionById(Long id) {
        return borrowTransactionRepository.findById(id);
    }
    
    /**
     * Get all transactions for a book
     * 
     * @param book The book
     * @return List of transactions for the book
     */
    public List<BorrowTransaction> getTransactionsByBook(Book book) {
        return borrowTransactionRepository.findByBook(book);
    }
    
    /**
     * Get all pending transactions for a book
     * 
     * @param book The book
     * @return List of pending transactions for the book
     */
    public List<BorrowTransaction> getPendingTransactionsByBook(Book book) {
        return borrowTransactionRepository.findByBookAndStatus(book, BorrowTransaction.TransactionStatus.PENDING);
    }
    
    /**
     * Get the latest transaction for a book
     * 
     * @param book The book
     * @return The latest transaction if found, empty otherwise
     */
    public Optional<BorrowTransaction> getLatestTransactionForBook(Book book) {
        return borrowTransactionRepository.findTopByBookOrderByBorrowDateDesc(book);
    }
}