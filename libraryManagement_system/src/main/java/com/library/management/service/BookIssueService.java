package com.library.management.service;

import com.library.management.model.BookIssue;
import com.library.management.model.Book;
import com.library.management.model.User;
import com.library.management.repository.BookIssueRepository;
import com.library.management.exception.LibraryException;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookIssueService {
    private final BookIssueRepository bookIssueRepository;
    
    public BookIssueService(BookIssueRepository bookIssueRepository) {
        this.bookIssueRepository = bookIssueRepository;
    }
    
    public BookIssue getBookIssueById(Long id) {
        return bookIssueRepository.findById(id)
            .orElseThrow(() -> new LibraryException("Book issue not found"));
    }
    
    public BookIssue issueBook(User user, Book book, int daysToReturn) {
        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No copies available");
        }
        
        BookIssue bookIssue = new BookIssue();
        bookIssue.setUser(user);
        bookIssue.setBook(book);
        bookIssue.setIssueDate(LocalDateTime.now());
        bookIssue.setDueDate(LocalDateTime.now().plusDays(daysToReturn));
        bookIssue.setReturned(false);
        
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        
        return bookIssueRepository.save(bookIssue);
    }
    
    public BookIssue returnBook(BookIssue bookIssue) {
        bookIssue.setReturnDate(LocalDateTime.now());
        bookIssue.setReturned(true);
        
        if (bookIssue.getDueDate().isBefore(LocalDateTime.now())) {
            // Calculate fine (e.g., $1 per day)
            long daysLate = java.time.Duration.between(bookIssue.getDueDate(), LocalDateTime.now()).toDays();
            bookIssue.setFine(daysLate * 1.0);
        }
        
        Book book = bookIssue.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        
        return bookIssueRepository.save(bookIssue);
    }
    
    public List<BookIssue> getOverdueBooks() {
        return bookIssueRepository.findByReturnedFalseAndDueDateBefore(LocalDateTime.now());
    }
    
    public List<BookIssue> getUserBookIssues(User user) {
        return bookIssueRepository.findByUser(user);
    }
    
    public List<BookIssue> getCurrentlyIssuedBooks() {
        return bookIssueRepository.findByReturnedFalse();
    }
}