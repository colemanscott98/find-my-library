DROP DATABASE IF EXISTS find_my_library;
CREATE DATABASE find_my_library;
USE find_my_library;

CREATE TABLE `user` (
    user_id CHAR(36) PRIMARY KEY,
    password_hash VARCHAR(2048) NOT NULL,
    disabled BOOLEAN NOT NULL DEFAULT FALSE,
    email VARCHAR(100) NOT NULL UNIQUE,
    first_name VARCHAR(50),
    last_name VARCHAR(50)
);

CREATE TABLE `role` (
    role_id CHAR(36) PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE user_role (
    user_id CHAR(36) NOT NULL,
    role_id CHAR(36) NOT NULL,
    CONSTRAINT pk_user_role PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user_role_user_id FOREIGN KEY (user_id) REFERENCES `user`(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_user_role_role_id FOREIGN KEY (role_id) REFERENCES `role`(role_id) ON DELETE CASCADE
);

CREATE TABLE libraries (
    library_id CHAR(36) PRIMARY KEY,
    `name` VARCHAR(100) NOT NULL,
    address VARCHAR(255) NOT NULL,
    latitude DECIMAL(9, 6) NOT NULL,
    longitude DECIMAL(9, 6) NOT NULL
);

CREATE TABLE books (
    book_id CHAR(36) PRIMARY KEY,
    isbn VARCHAR(13) NOT NULL UNIQUE,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(100) NOT NULL,
    publisher VARCHAR(100),
    publication_year INT,
    genre VARCHAR(50),
    `description` TEXT
);

CREATE TABLE `status` (
    status_id INT PRIMARY KEY AUTO_INCREMENT,
    `name` VARCHAR(50) NOT NULL UNIQUE
);

INSERT INTO `status` (status_id, `name`) VALUES
(1, 'available'),
(2, 'not available');

CREATE TABLE library_books (
    library_book_id CHAR(36) PRIMARY KEY,
    library_id CHAR(36) NOT NULL,
    book_id CHAR(36) NOT NULL,
    status_id INT NOT NULL,
    added_on DATE NOT NULL,
    FOREIGN KEY (library_id) REFERENCES libraries(library_id) ON DELETE CASCADE,
    FOREIGN KEY (book_id) REFERENCES books(book_id) ON DELETE CASCADE,
    UNIQUE (library_id, book_id)
);

CREATE TABLE checkouts (
    checkout_id CHAR(36) PRIMARY KEY,
    user_id CHAR(36) NOT NULL,
    library_book_id CHAR(36) NOT NULL,
    checkout_date DATE NOT NULL,
    FOREIGN KEY (user_id) REFERENCES `user`(user_id) ON DELETE CASCADE,
    FOREIGN KEY (library_book_id) REFERENCES library_books(library_book_id) ON DELETE CASCADE
);

CREATE TABLE donations (
    donation_id CHAR(36) PRIMARY KEY,
    user_id CHAR(36) NOT NULL,
    library_id CHAR(36) NOT NULL,
    isbn VARCHAR(13) NOT NULL,
    donation_date DATE NOT NULL,
    FOREIGN KEY (user_id) REFERENCES `user`(user_id) ON DELETE CASCADE,
    FOREIGN KEY (library_id) REFERENCES libraries(library_id) ON DELETE CASCADE,
    FOREIGN KEY (isbn) REFERENCES books(isbn) ON DELETE CASCADE
);
