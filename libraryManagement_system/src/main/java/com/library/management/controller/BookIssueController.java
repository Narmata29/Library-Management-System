package com.library.management.controller;

import com.library.management.model.BookIssue;
import com.library.management.model.Book;
import com.library.management.model.User;
import com.library.management.service.BookIssueService;
import com.library.management.service.BookService;
import com.library.management.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/issues")
public class BookIssueController {
    private final BookIssueService bookIssueService;
    private final BookService bookService;
    private final UserService userService;
    
    public BookIssueController(BookIssueService bookIssueService, BookService bookService, UserService userService) {
        this.bookIssueService = bookIssueService;
        this.bookService = bookService;
        this.userService = userService;
    }
    
    @GetMapping("/issue/{userId}/{bookId}")
    public String issueBook(@PathVariable Long userId, @PathVariable Long bookId) {
        User user = userService.getUserById(userId);
        Book book = bookService.getBookById(bookId);
        bookIssueService.issueBook(user, book, 14); // 14 days lending period
        return "redirect:/books";
    }
    
    @GetMapping("/return/{issueId}")
    public String returnBook(@PathVariable Long issueId) {
        BookIssue bookIssue = bookIssueService.getBookIssueById(issueId);
        bookIssueService.returnBook(bookIssue);
        return "redirect:/issues/my-books";
    }
    
    @GetMapping("/my-books")
    public String getMyBooks(Model model) {
        User currentUser = userService.getCurrentUser();
        model.addAttribute("bookIssues", bookIssueService.getUserBookIssues(currentUser));
        return "issues/my-books";
    }
    
    @GetMapping("/overdue")
    public String getOverdueBooks(Model model) {
        model.addAttribute("overdueIssues", bookIssueService.getOverdueBooks());
        return "issues/overdue";
    }
}