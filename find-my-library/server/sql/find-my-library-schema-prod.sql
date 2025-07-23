DROP DATABASE IF EXISTS find_my_library;
CREATE DATABASE find_my_library;
USE find_my_library;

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

-- Data

INSERT INTO role (role_id, name) VALUES
	('80ea3b4f-7a1b-44e6-8790-0232d76d9f41', 'USER'),
	('648c3c55-3aea-4e23-a2a6-a144512530f1', 'ADMIN');

INSERT INTO app_user (app_user_id, password_hash, email, first_name, last_name, disabled) VALUES
	('ceb4d7e4-54ff-4398-9bc0-fa17aa46c725', '$2a$10$.sEuEEmgglyG1Rr52DvYhe1n2FQoLkVgMNFBLnmkQ97nYYWPBybKK', 'user@mail.com', 'John', 'User', FALSE), -- password = password123
	('6aaba677-485c-4dc5-9ec2-4194b3c2df2b', '$2a$10$4gpQ1BXy5po.eYUVCcaEGOBfNC4lXXtAIvfXnit4xsYjM7ImQDmKy', 'admin@mail.com', 'Jane', 'Admin', FALSE); -- password = adminpassword

INSERT INTO app_user_role (app_user_id, role_id) VALUES
	((SELECT app_user_id FROM app_user WHERE email = 'user@mail.com'), (SELECT role_id FROM `role` WHERE name = 'USER')),
    ((SELECT app_user_id FROM app_user WHERE email = 'admin@mail.com'), (SELECT role_id FROM `role` WHERE name = 'USER')),
	((SELECT app_user_id FROM app_user WHERE email = 'admin@mail.com'), (SELECT role_id FROM `role` WHERE name = 'ADMIN'));

INSERT INTO libraries (library_id, `name`, address, latitude, longitude) VALUES
	('1e4b2efc-e321-44e9-9687-478aab1c6840', 'Main Library', '123 Main St', 28.415938, -81.342027),
    ('5f563a30-2d54-4a60-ab81-74702119eecb', 'Second Library', '765 First St', 39.875195, -82.953626),
    ('de4145a9-ca98-4571-ad11-8a046778c8d3', 'Secret Library', '1800 Temple Lane', 38.986693, -104.807186);

INSERT INTO books (book_id, isbn, title, author, publisher, publication_year, genre) VALUES
	('18c56d79-f41b-4f39-ba69-98e7f07bf103', '1234567890123', 'Sample Book', 'Author Name', 'Publisher', 2020, 'Fiction'),
    ('37804779-6332-431e-b937-532a98483301', '9801234151123', 'Life Manual', 'PJ Author', 'RandomHouse', 1987, 'Non-Fiction'),
    ('f275fcf7-b670-4ce3-8309-b096c0452f8f', '2134125970017', 'Cooking Made Easy', 'Martha', 'Gardens', 2005, 'Non-Fiction');

INSERT INTO library_books (library_book_id, library_id, book_id, status_id, added_on) VALUES
	('7d9bcd8c-033f-4d49-bb1d-ba287ab89484', (SELECT library_id FROM libraries WHERE name = 'Main Library'),
	(SELECT book_id FROM books WHERE isbn = '1234567890123'), 1, CURDATE()),
    ('036fd65c-20c2-4279-9010-469cdd8967fb', (SELECT library_id FROM libraries WHERE name = 'Second Library'),
	(SELECT book_id FROM books WHERE isbn = '9801234151123'), 2, CURDATE()),
    ('cd40f700-78b1-4e52-84c4-1402aaada55a', (SELECT library_id FROM libraries WHERE name = 'Secret Library'),
	(SELECT book_id FROM books WHERE isbn = '2134125970017'), 2, CURDATE());

INSERT INTO checkouts (checkout_id, app_user_id, library_book_id, checkout_date) VALUES
	('de0cb5d6-cc75-4c07-a93c-e29ffeb95442',
	 (SELECT app_user_id FROM app_user WHERE email = 'user@mail.com'),
	 (SELECT library_book_id FROM library_books WHERE library_id = (SELECT library_id FROM libraries WHERE name = 'Main Library')),
	 CURDATE());

INSERT INTO donations (donation_id, app_user_id, library_id, isbn, donation_date) VALUES
	('6d1b41f3-fd4e-4ab2-8f02-907a6e92a7af',
	 (SELECT app_user_id FROM app_user WHERE email = 'user@mail.com'),
	 (SELECT library_id FROM libraries WHERE name = 'Main Library'),
	 '1234567890123',
	 CURDATE());