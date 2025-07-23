DROP DATABASE IF EXISTS find_my_library_test;
CREATE DATABASE find_my_library_test;
USE find_my_library_test;

CREATE TABLE app_user (
    app_user_id CHAR(36) PRIMARY KEY,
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

CREATE TABLE app_user_role (
    app_user_id CHAR(36) NOT NULL,
    role_id CHAR(36) NOT NULL,
    CONSTRAINT pk_app_user_role PRIMARY KEY (app_user_id, role_id),
    CONSTRAINT fk_app_user_role_app_user_id FOREIGN KEY (app_user_id) REFERENCES app_user (app_user_id) ON DELETE CASCADE,
    CONSTRAINT fk_app_user_role_role_id FOREIGN KEY (role_id) REFERENCES `role`(role_id) ON DELETE CASCADE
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
    FOREIGN KEY (book_id) REFERENCES books(book_id) ON DELETE CASCADE
    -- UNIQUE (library_id, book_id)
);

CREATE TABLE checkouts (
    checkout_id CHAR(36) PRIMARY KEY,
    app_user_id CHAR(36) NOT NULL,
    library_book_id CHAR(36) NOT NULL,
    checkout_date DATE NOT NULL,
    FOREIGN KEY (app_user_id) REFERENCES app_user (app_user_id) ON DELETE CASCADE,
    FOREIGN KEY (library_book_id) REFERENCES library_books(library_book_id) ON DELETE CASCADE
);

CREATE TABLE donations (
    donation_id CHAR(36) PRIMARY KEY,
    app_user_id CHAR(36) NOT NULL,
    library_id CHAR(36) NOT NULL,
    isbn VARCHAR(13) NOT NULL,
    donation_date DATE NOT NULL,
    FOREIGN KEY (app_user_id) REFERENCES app_user (app_user_id) ON DELETE CASCADE,
    FOREIGN KEY (library_id) REFERENCES libraries(library_id) ON DELETE CASCADE,
    FOREIGN KEY (isbn) REFERENCES books(isbn) ON DELETE CASCADE
);

DELIMITER //

CREATE PROCEDURE set_known_good_state()
BEGIN

	SET FOREIGN_KEY_CHECKS = 0;

	TRUNCATE TABLE `role`;
	DELETE FROM checkouts;
    DELETE FROM donations;
    DELETE FROM library_books;
    DELETE FROM app_user_role;
	DELETE FROM app_user;
	DELETE FROM libraries;
	DELETE FROM books;
	DELETE FROM `status`;

	ALTER TABLE `status` AUTO_INCREMENT = 1;

	SET FOREIGN_KEY_CHECKS = 1;

INSERT INTO `status` (status_id, `name`) VALUES
	(1, 'available'),
	(2, 'not available');

INSERT INTO `role` (role_id, name) VALUES
	(UUID(), 'USER'),
	(UUID(), 'ADMIN');

INSERT INTO app_user (app_user_id, password_hash, email, first_name, last_name, disabled) VALUES
    ('e72d9143-9264-4deb-88cc-cbe11d71bde5', '$2a$10$.sEuEEmgglyG1Rr52DvYhe1n2FQoLkVgMNFBLnmkQ97nYYWPBybKK', 'user@mail.com', 'John', 'User', FALSE), -- password = password123
	(UUID(), '$2a$10$4gpQ1BXy5po.eYUVCcaEGOBfNC4lXXtAIvfXnit4xsYjM7ImQDmKy', 'admin@mail.com', 'Jane', 'Admin', FALSE); -- password = adminpassword

INSERT INTO app_user_role (app_user_id, role_id) VALUES
	((SELECT app_user_id FROM app_user WHERE email = 'user@mail.com'), (SELECT role_id FROM `role` WHERE name = 'USER')),
    ((SELECT app_user_id FROM app_user WHERE email = 'admin@mail.com'), (SELECT role_id FROM `role` WHERE name = 'USER')),
	((SELECT app_user_id FROM app_user WHERE email = 'admin@mail.com'), (SELECT role_id FROM `role` WHERE name = 'ADMIN'));

INSERT INTO libraries (library_id, `name`, address, latitude, longitude) VALUES
	('d77a60c5-9438-4616-bcf3-dcdee81ef151', 'Main Library', '123 Main St', 28.415938, -81.342027),
    (UUID(), 'Second Library', '765 First St', 39.875195, -82.953626),
    (UUID(), 'Secret Library', '1800 Temple Lane', 38.986693, -104.807186);

INSERT INTO books (book_id, isbn, title, author, publisher, publication_year, genre) VALUES
	('c36e16c3-a30a-4a56-8324-3d13f95bc413', '1234567890123', 'Sample Book', 'Author Name', 'Publisher', 2020, 'Fiction'),
    (UUID(), '9801234151123', 'Life Manual', 'PJ Author', 'RandomHouse', 1987, 'Non-Fiction'),
    (UUID(), '2134125970017', 'Cooking Made Easy', 'Martha', 'Gardens', 2005, 'Non-Fiction');

INSERT INTO library_books (library_book_id, library_id, book_id, status_id, added_on) VALUES
	('6456de60-ab0f-4238-b079-13785e9caf1a', (SELECT library_id FROM libraries WHERE name = 'Main Library'),
	(SELECT book_id FROM books WHERE isbn = '1234567890123'), 1, CURDATE()),
    (UUID(), (SELECT library_id FROM libraries WHERE name = 'Second Library'),
	(SELECT book_id FROM books WHERE isbn = '9801234151123'), 2, CURDATE()),
    (UUID(), (SELECT library_id FROM libraries WHERE name = 'Secret Library'),
	(SELECT book_id FROM books WHERE isbn = '2134125970017'), 2, CURDATE());

INSERT INTO checkouts (checkout_id, app_user_id, library_book_id, checkout_date) VALUES
	('f2325511-5aa7-4879-9ef8-a5f7c4558591',
	 (SELECT app_user_id FROM app_user WHERE email = 'user@mail.com'),
	 (SELECT library_book_id FROM library_books WHERE library_id = (SELECT library_id FROM libraries WHERE name = 'Main Library')),
	 CURDATE());

INSERT INTO donations (donation_id, app_user_id, library_id, isbn, donation_date) VALUES
	('3d299b24-be26-4ff0-894a-93fdb5e7ef92',
	 (SELECT app_user_id FROM app_user WHERE email = 'user@mail.com'),
	 (SELECT library_id FROM libraries WHERE name = 'Main Library'),
	 '1234567890123',
	 CURDATE());
     
END //

DELIMITER ;