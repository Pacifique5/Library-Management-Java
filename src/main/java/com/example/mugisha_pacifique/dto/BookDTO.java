package com.example.mugisha_pacifique.dto;

import com.example.mugisha_pacifique.model.Book;

/**
 * Data Transfer Object for Book
 */
public class BookDTO {
    
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private String availabilityStatus;
    
    // Default constructor
    public BookDTO() {
    }
    
    // Constructor with parameters
    public BookDTO(Long id, String title, String author, String isbn, String availabilityStatus) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.availabilityStatus = availabilityStatus;
    }
    
    // Convert from Entity to DTO
    public static BookDTO fromEntity(Book book) {
        return new BookDTO(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getAvailabilityStatus().name()
        );
    }
    
    // Convert from DTO to Entity
    public Book toEntity() {
        Book book = new Book();
        book.setId(this.id);
        book.setTitle(this.title);
        book.setAuthor(this.author);
        book.setIsbn(this.isbn);
        if (this.availabilityStatus != null) {
            book.setAvailabilityStatus(Book.AvailabilityStatus.valueOf(this.availabilityStatus));
        }
        return book;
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
    
    public String getAvailabilityStatus() {
        return availabilityStatus;
    }
    
    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}