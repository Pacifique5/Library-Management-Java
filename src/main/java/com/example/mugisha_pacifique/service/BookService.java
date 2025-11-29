package com.example.mugisha_pacifique.service;

import com.example.mugisha_pacifique.model.Book;
import com.example.mugisha_pacifique.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    
    private final BookRepository bookRepository;
    
    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    
    /**
     * Create a new book
     * 
     * @param book The book to create
     * @return The created book
     * @throws IllegalArgumentException if a book with the same ISBN already exists
     */
    public Book createBook(Book book) {
        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new IllegalArgumentException("A book with ISBN " + book.getIsbn() + " already exists");
        }
        return bookRepository.save(book);
    }
    
    /**
     * Get all books
     * 
     * @return List of all books
     */
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    /**
     * Get a book by its ID
     * 
     * @param id The book ID
     * @return The book if found, empty otherwise
     */
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }
    
    /**
     * Get a book by its ISBN
     * 
     * @param isbn The book ISBN
     * @return The book if found, empty otherwise
     */
    public Optional<Book> getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }
    
    /**
     * Update a book
     * 
     * @param id The book ID
     * @param bookDetails The updated book details
     * @return The updated book
     * @throws IllegalArgumentException if the book is not found
     */
    public Book updateBook(Long id, Book bookDetails) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + id));
        
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setAvailabilityStatus(bookDetails.getAvailabilityStatus());
        
        return bookRepository.save(book);
    }
    
    /**
     * Delete a book
     * 
     * @param id The book ID
     * @throws IllegalArgumentException if the book is not found
     */
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new IllegalArgumentException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }
    
    /**
     * Check if a book is available
     * 
     * @param isbn The book ISBN
     * @return true if the book is available, false otherwise
     * @throws IllegalArgumentException if the book is not found
     */
    public boolean isBookAvailable(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ISBN: " + isbn));
        
        return book.getAvailabilityStatus() == Book.AvailabilityStatus.AVAILABLE;
    }
    
    /**
     * Update book availability status
     * 
     * @param isbn The book ISBN
     * @param status The new availability status
     * @return The updated book
     * @throws IllegalArgumentException if the book is not found
     */
    public Book updateBookAvailability(String isbn, Book.AvailabilityStatus status) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ISBN: " + isbn));
        
        book.setAvailabilityStatus(status);
        return bookRepository.save(book);
    }
}