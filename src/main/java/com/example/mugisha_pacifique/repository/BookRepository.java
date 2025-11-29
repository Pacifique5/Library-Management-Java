package com.example.mugisha_pacifique.repository;

import com.example.mugisha_pacifique.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    // Find a book by its ISBN
    Optional<Book> findByIsbn(String isbn);
    
    // Check if a book with the given ISBN exists
    boolean existsByIsbn(String isbn);
}