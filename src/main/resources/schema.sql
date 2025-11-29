-- PostgreSQL Database Schema for Library Management System

-- Create database (Run this separately in psql or pgAdmin)
-- CREATE DATABASE librarydb;

-- Connect to the database
-- \c librarydb

-- Create books table
CREATE TABLE IF NOT EXISTS books (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    isbn VARCHAR(50) NOT NULL UNIQUE,
    availability_status VARCHAR(20) NOT NULL
);

-- Create borrow_transactions table
CREATE TABLE IF NOT EXISTS borrow_transactions (
    id SERIAL PRIMARY KEY,
    book_id BIGINT NOT NULL,
    borrower_name VARCHAR(255) NOT NULL,
    borrow_date TIMESTAMP NOT NULL,
    return_date TIMESTAMP,
    status VARCHAR(20) NOT NULL,
    CONSTRAINT fk_book FOREIGN KEY (book_id) REFERENCES books(id)
);

-- Create index on isbn for faster lookups
CREATE INDEX IF NOT EXISTS idx_books_isbn ON books(isbn);

-- Create index on book_id for faster joins
CREATE INDEX IF NOT EXISTS idx_borrow_transactions_book_id ON borrow_transactions(book_id);

-- Create index on status for filtering transactions
CREATE INDEX IF NOT EXISTS idx_borrow_transactions_status ON borrow_transactions(status);