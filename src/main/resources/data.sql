-- Sample data for Library Management System

-- Sample books
INSERT INTO books (title, author, isbn, availability_status)
VALUES 
    ('The Great Gatsby', 'F. Scott Fitzgerald', '9780743273565', 'AVAILABLE'),
    ('To Kill a Mockingbird', 'Harper Lee', '9780061120084', 'AVAILABLE'),
    ('1984', 'George Orwell', '9780451524935', 'AVAILABLE'),
    ('Pride and Prejudice', 'Jane Austen', '9780141439518', 'AVAILABLE'),
    ('The Catcher in the Rye', 'J.D. Salinger', '9780316769488', 'AVAILABLE');

-- Sample borrow transactions
INSERT INTO borrow_transactions (book_id, borrower_name, borrow_date, return_date, status)
VALUES 
    (1, 'John Doe', '2023-06-01 10:00:00', '2023-06-15 14:30:00', 'RETURNED'),
    (2, 'Jane Smith', '2023-06-05 11:30:00', NULL, 'PENDING'),
    (3, 'Bob Johnson', '2023-06-10 09:15:00', '2023-06-25 16:45:00', 'RETURNED'),
    (4, 'Alice Brown', '2023-06-15 13:45:00', NULL, 'PENDING');

-- Update availability status based on pending transactions
UPDATE books SET availability_status = 'BORROWED' WHERE id IN (2, 4);