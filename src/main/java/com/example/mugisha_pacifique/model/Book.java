package com.example.mugisha_pacifique.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
public class Book {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String author;
    
    @Column(nullable = false, unique = true)
    private String isbn;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AvailabilityStatus availabilityStatus;
    
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    private List<BorrowTransaction> transactions = new ArrayList<>();
    
    // Enum for availability status
    public enum AvailabilityStatus {
        AVAILABLE, BORROWED
    }
    
    // Default constructor
    public Book() {
        this.availabilityStatus = AvailabilityStatus.AVAILABLE;
    }
    
    // Constructor with parameters
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.availabilityStatus = AvailabilityStatus.AVAILABLE;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public AvailabilityStatus getAvailabilityStatus() {
        return availabilityStatus;
    }
    
    public void setAvailabilityStatus(AvailabilityStatus availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
    
    public List<BorrowTransaction> getTransactions() {
        return transactions;
    }
    
    public void setTransactions(List<BorrowTransaction> transactions) {
        this.transactions = transactions;
    }
}