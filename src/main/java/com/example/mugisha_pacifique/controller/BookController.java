package com.example.mugisha_pacifique.controller;

import com.example.mugisha_pacifique.dto.BookDTO;
import com.example.mugisha_pacifique.model.Book;
import com.example.mugisha_pacifique.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/books")
public class BookController {
    
    private final BookService bookService;
    
    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    
    /**
     * Create a new book
     * 
     * @param bookDTO The book data
     * @return ResponseEntity with the created book details
     */
    @PostMapping
    public ResponseEntity<BookDTO> createBook(@RequestBody BookDTO bookDTO) {
        try {
            Book book = bookDTO.toEntity();
            Book createdBook = bookService.createBook(book);
            return new ResponseEntity<>(BookDTO.fromEntity(createdBook), HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    /**
     * Get all books
     * 
     * @return ResponseEntity with a list of all books
     */
    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        List<BookDTO> bookDTOs = books.stream()
                .map(BookDTO::fromEntity)
                .collect(Collectors.toList());
        return new ResponseEntity<>(bookDTOs, HttpStatus.OK);
    }
    
    /**
     * Get a book by its ISBN
     * 
     * @param isbn The book ISBN
     * @return ResponseEntity with the book details if found
     */
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookDTO> getBookByIsbn(@PathVariable String isbn) {
        return bookService.getBookByIsbn(isbn)
                .map(book -> new ResponseEntity<>(BookDTO.fromEntity(book), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    /**
     * Check book availability
     * 
     * @param isbn The book ISBN
     * @return ResponseEntity with the availability status
     */
    @GetMapping("/availability/{isbn}")
    public ResponseEntity<String> checkBookAvailability(@PathVariable String isbn) {
        try {
            boolean isAvailable = bookService.isBookAvailable(isbn);
            String status = isAvailable ? "AVAILABLE" : "BORROWED";
            return new ResponseEntity<>(status, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * Update a book
     * 
     * @param id The book ID
     * @param bookDTO The updated book data
     * @return ResponseEntity with the updated book details
     */
    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id, @RequestBody BookDTO bookDTO) {
        try {
            Book book = bookDTO.toEntity();
            Book updatedBook = bookService.updateBook(id, book);
            return new ResponseEntity<>(BookDTO.fromEntity(updatedBook), HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * Delete a book
     * 
     * @param id The book ID
     * @return ResponseEntity with no content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        try {
            bookService.deleteBook(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}