package com.example.mugisha_pacifique.controller;

import com.example.mugisha_pacifique.dto.BorrowTransactionDTO;
import com.example.mugisha_pacifique.model.BorrowTransaction;
import com.example.mugisha_pacifique.service.BorrowingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/borrowings")
public class BorrowingController {
    
    private final BorrowingService borrowingService;
    
    @Autowired
    public BorrowingController(BorrowingService borrowingService) {
        this.borrowingService = borrowingService;
    }
    
    /**
     * Create a new borrowing transaction
     * 
     * @param transactionDTO The transaction data
     * @return ResponseEntity with the created transaction details
     */
    @PostMapping
    public ResponseEntity<BorrowTransactionDTO> borrowBook(@RequestBody BorrowTransactionDTO transactionDTO) {
        try {
            BorrowTransaction transaction = borrowingService.borrowBook(
                    transactionDTO.getIsbn(),
                    transactionDTO.getBorrowerName(),
                    transactionDTO.getBorrowDate() != null ? transactionDTO.getBorrowDate() : LocalDateTime.now()
            );
            return new ResponseEntity<>(BorrowTransactionDTO.fromEntity(transaction), HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    /**
     * Return a book
     * 
     * @param id The transaction ID
     * @return ResponseEntity with the updated transaction details
     */
    @PutMapping("/{id}/return")
    public ResponseEntity<BorrowTransactionDTO> returnBook(@PathVariable Long id) {
        try {
            BorrowTransaction transaction = borrowingService.returnBook(id, LocalDateTime.now());
            return new ResponseEntity<>(BorrowTransactionDTO.fromEntity(transaction), HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    /**
     * Get all transactions
     * 
     * @return ResponseEntity with a list of all transactions
     */
    @GetMapping
    public ResponseEntity<List<BorrowTransactionDTO>> getAllTransactions() {
        List<BorrowTransaction> transactions = borrowingService.getAllTransactions();
        List<BorrowTransactionDTO> transactionDTOs = transactions.stream()
                .map(BorrowTransactionDTO::fromEntity)
                .collect(Collectors.toList());
        return new ResponseEntity<>(transactionDTOs, HttpStatus.OK);
    }
    
    /**
     * Get a transaction by its ID
     * 
     * @param id The transaction ID
     * @return ResponseEntity with the transaction details if found
     */
    @GetMapping("/{id}")
    public ResponseEntity<BorrowTransactionDTO> getTransactionById(@PathVariable Long id) {
        return borrowingService.getTransactionById(id)
                .map(transaction -> new ResponseEntity<>(BorrowTransactionDTO.fromEntity(transaction), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}