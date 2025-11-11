-- Insert initial admin user
INSERT INTO library_user (username, password, email, full_name, role)
VALUES ('admin', '$2a$10$4/uP6jJxGHv.RREpgG3EaOxO1UMM87Kt.NGT.yxF1yKHs0Y6kA.X2', 'admin@library.com', 'System Administrator', 'LIBRARIAN');

-- Insert some sample books
INSERT INTO book (title, author, isbn, available)
VALUES ('The Great Gatsby', 'F. Scott Fitzgerald', '9780743273565', true),
       ('To Kill a Mockingbird', 'Harper Lee', '9780446310789', true),
       ('1984', 'George Orwell', '9780451524935', true);