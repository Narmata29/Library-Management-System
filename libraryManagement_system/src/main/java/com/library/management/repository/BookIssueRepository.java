package com.library.management.repository;

import com.library.management.model.BookIssue;
import com.library.management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {
    List<BookIssue> findByUser(User user);
    List<BookIssue> findByReturnedFalseAndDueDateBefore(LocalDateTime date);
    List<BookIssue> findByReturnedFalse();
}