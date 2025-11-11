package com.library.management.service;

import com.library.management.model.Book;
import com.library.management.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    
    public Book addBook(Book book) {
        // Ensure availableCopies is set when adding a new book
        if (book.getAvailableCopies() == null) {
            if (book.getTotalCopies() != null && book.getTotalCopies() > 0) {
                book.setAvailableCopies(book.getTotalCopies());
            } else if (book.getTotalCopies() != null) {
                book.setAvailableCopies(book.getTotalCopies());
            } else {
                book.setAvailableCopies(0);
            }
        }
        // Ensure totalCopies is set
        if (book.getTotalCopies() == null) {
            book.setTotalCopies(book.getAvailableCopies() != null ? book.getAvailableCopies() : 1);
        }
        // Ensure availableCopies doesn't exceed totalCopies
        if (book.getAvailableCopies() > book.getTotalCopies()) {
            book.setAvailableCopies(book.getTotalCopies());
        }
        return bookRepository.save(book);
    }
    
    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }
    
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
    
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Book not found"));
    }
    
    public List<Book> searchBooks(String keyword) {
        java.util.Set<Long> bookIds = new java.util.HashSet<>();
        List<Book> books = new java.util.ArrayList<>();
        
        // Search by title
        for (Book book : bookRepository.findByTitleContainingIgnoreCase(keyword)) {
            if (!bookIds.contains(book.getId())) {
                bookIds.add(book.getId());
                books.add(book);
            }
        }
        
        // Search by author
        for (Book book : bookRepository.findByAuthorContainingIgnoreCase(keyword)) {
            if (!bookIds.contains(book.getId())) {
                bookIds.add(book.getId());
                books.add(book);
            }
        }
        
        // Search by category
        for (Book book : bookRepository.findByCategoryContainingIgnoreCase(keyword)) {
            if (!bookIds.contains(book.getId())) {
                bookIds.add(book.getId());
                books.add(book);
            }
        }
        
        return books;
    }
    
    public Book findByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }
    
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}