package com.library.management.scheduler;

import com.library.management.model.BookIssue;
import com.library.management.service.BookIssueService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OverdueBookScheduler {
    private final BookIssueService bookIssueService;
    
    public OverdueBookScheduler(BookIssueService bookIssueService) {
        this.bookIssueService = bookIssueService;
    }
    
    @Scheduled(cron = "0 0 10 * * ?") // Run at 10 AM every day
    public void checkOverdueBooks() {
        List<BookIssue> overdueBooks = bookIssueService.getOverdueBooks();
        
        // In a real application, you would:
        // 1. Send email notifications to users
        // 2. Send notifications to librarians
        // 3. Log the overdue books
        // 4. Update fine calculations
        
        for (BookIssue bookIssue : overdueBooks) {
            System.out.println("Overdue book: " + bookIssue.getBook().getTitle() + 
                " by user: " + bookIssue.getUser().getUsername());
        }
    }
}