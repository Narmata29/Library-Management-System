package com.library.management.controller;

import com.library.management.model.Book;
import com.library.management.model.User;
import com.library.management.service.BookService;
import com.library.management.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    private final UserService userService;
    
    public BookController(BookService bookService, UserService userService) {
        this.bookService = bookService;
        this.userService = userService;
    }
    
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        try {
            User currentUser = userService.getCurrentUser();
            model.addAttribute("currentUser", currentUser);
        } catch (Exception e) {
            // User not authenticated, that's ok
        }
        return "books/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }
    
    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book, Model model) {
        try {
            // Validate required fields
            if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
                model.addAttribute("error", "Title is required");
                model.addAttribute("book", book);
                return "books/form";
            }
            if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
                model.addAttribute("error", "Author is required");
                model.addAttribute("book", book);
                return "books/form";
            }
            if (book.getIsbn() == null || book.getIsbn().trim().isEmpty()) {
                model.addAttribute("error", "ISBN is required");
                model.addAttribute("book", book);
                return "books/form";
            }
            if (book.getTotalCopies() == null || book.getTotalCopies() < 1) {
                model.addAttribute("error", "Total copies must be at least 1");
                model.addAttribute("book", book);
                return "books/form";
            }
            
            bookService.addBook(book);
            return "redirect:/books?success=added";
        } catch (Exception e) {
            e.printStackTrace(); // Log the error
            model.addAttribute("error", "Error adding book: " + e.getMessage());
            model.addAttribute("book", book);
            return "books/form";
        }
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.getBookById(id));
        return "books/form";
    }
    
    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book) {
        book.setId(id);
        bookService.updateBook(book);
        return "redirect:/books";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
    
    @GetMapping("/search")
    public String searchBooks(@RequestParam String keyword, Model model) {
        model.addAttribute("books", bookService.searchBooks(keyword));
        try {
            User currentUser = userService.getCurrentUser();
            model.addAttribute("currentUser", currentUser);
        } catch (Exception e) {
            // User not authenticated, that's ok
        }
        return "books/list";
    }
}