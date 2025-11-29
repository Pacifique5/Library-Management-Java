package com.example.mugisha_pacifique.dto;

import com.example.mugisha_pacifique.model.BorrowTransaction;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for BorrowTransaction
 */
public class BorrowTransactionDTO {
    
    private Long id;
    private String isbn;
    private String borrowerName;
    private LocalDateTime borrowDate;
    private LocalDateTime returnDate;
    private String status;
    
    // Default constructor
    public BorrowTransactionDTO() {
    }
    
    // Constructor with parameters
    public BorrowTransactionDTO(Long id, String isbn, String borrowerName, LocalDateTime borrowDate, 
                               LocalDateTime returnDate, String status) {
        this.id = id;
        this.isbn = isbn;
        this.borrowerName = borrowerName;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.status = status;
    }
    
    // Convert from Entity to DTO
    public static BorrowTransactionDTO fromEntity(BorrowTransaction transaction) {
        return new BorrowTransactionDTO(
                transaction.getId(),
                transaction.getBook().getIsbn(),
                transaction.getBorrowerName(),
                transaction.getBorrowDate(),
                transaction.getReturnDate(),
                transaction.getStatus().name()
        );
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public String getBorrowerName() {
        return borrowerName;
    }
    
    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }
    
    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }
    
    public void setBorrowDate(LocalDateTime borrowDate) {
        this.borrowDate = borrowDate;
    }
    
    public LocalDateTime getReturnDate() {
        return returnDate;
    }
    
    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
}