# Outdoor Library System SQL Schema

This is an outline of the SQL schema for an outdoor library system, designed to manage small local libraries where 
users can check out, return, and donate books. The schema utilizes MySQL.

## Tables


### user
Stores user information with security features.

| Column        | Type          | Constraints             | Description                     |
|---------------|---------------|-------------------------|---------------------------------|
| user_id       | CHAR(36)      | PRIMARY KEY             | Unique id for the user          |
| first_name    | VARCHAR(50)   |                         | User's first name               |
| last_name     | VARCHAR(50)   |                         | User's last name                |
| password_hash | VARCHAR(2048) | NOT NULL                | Hashed password                 |
| email         | VARCHAR(100)  | NOT NULL, UNIQUE        | User's email address (for Login |
| disabled      | BOOLEAN       | NOT NULL, DEFAULT FALSE | Able to enable/disable user     |

**Purpose**: Manages user accounts.


### role

Defines roles for access. ("USER", "ADMIN").

| Column  | Type        | Constraints      | Description        |
|---------|-------------|------------------|--------------------|
| role_id | CHAR(36)    | PRIMARY KEY      | Unique id for role |
| name    | VARCHAR(50) | NOT NULL, UNIQUE | Role name          |

**Purpose**: Stores available roles for access control.


### user_role
Maps users to roles for access control.

| Column  | Type     | Constraints                        | Description              |
|---------|----------|------------------------------------|--------------------------|
| user_id | CHAR(36) | NOT NULL, PRIMARY KEY, FOREIGN KEY | References user(user_id) |
| role_id | CHAR(36) | NOT NULL, PRIMARY KEY, FOREIGN KEY | References role(role_id) |

**Purpose**: Assigns roles to users.


### libraries
Stores outdoor library locations.

| Column     | Type         | Constraints | Description               |
|------------|--------------|-------------|---------------------------|
| library_id | CHAR(36)     | PRIMARY KEY | Unique id for the library |
| name       | VARCHAR(100) | NOT NULL    | Library name              |
| address    | VARCHAR(255) | NOT NULL    | Library address           |
| latitude   | DECIMAL(9,6) | NOT NULL    | Latitude for Google Maps  |
| longitude  | DECIMAL(9,6) | NOT NULL    | Longitude for Google Maps |

**Purpose**: Stores library with details for map integration.


### books
Stores book metadata fetched from a book API.

| Column           | Type         | Constraints      | Description                         |
|------------------|--------------|------------------|-------------------------------------|
| book_id          | CHAR(36)     | PRIMARY KEY      | Unique id for the book              |
| isbn             | VARCHAR(13)  | NOT NULL, UNIQUE | ISBN for unique book identification |
| title            | VARCHAR(255) | NOT NULL         | Book title                          |
| author           | VARCHAR(100) | NOT NULL         | Book author                         |
| publisher        | VARCHAR(100) |                  | Book publisher                      |
| publication_year | INT          |                  | Publication year                    |
| genre            | VARCHAR(50)  |                  | Book genre                          |
| description      | TEXT         |                  | Book description                    |

**Purpose**: Stores book details, typically populated via a book API.


### status
Stores status types for a book.

| Column    | Type        | Constraints                 | Description             |
|-----------|-------------|-----------------------------|-------------------------|
| status_id | CHAR(36)    | PRIMARY KEY, AUTO INCREMENT | Unique id for the entry |
| name      | VARCHAR(50) | NOT NULL, UNIQUE            | Status description      |

**Purpose**: Allows books to have certain a certain status.


### library_books
Tracks books available at each library.

| Column          | Type     | Constraints           | Description                      |
|-----------------|----------|-----------------------|----------------------------------|
| library_book_id | CHAR(36) | PRIMARY KEY           | Unique id for the entry          |
| library_id      | CHAR(36) | NOT NULL, FOREIGN KEY | References Libraries(library_id) |
| book_id         | CHAR(36) | NOT NULL, FOREIGN KEY | References Books(book_id)        |
| status_id       | CHAR(36) | NOT NULL              | Book availability status         |
| added_on        | DATE     | NOT NULL              | Date when added to library       |

**Purpose**: Manages the relationships between libraries and books.


### checkouts
Tracks book checkouts.

| Column          | Type     | Constraints           | Description                              |
|-----------------|----------|-----------------------|------------------------------------------|
| checkout_id     | CHAR(36) | PRIMARY KEY           | Unique id for the checkout               |
| user_id         | CHAR(36) | NOT NULL, FOREIGN KEY | References user(user_id)                 |
| library_book_id | CHAR(36) | NOT NULL, FOREIGN KEY | References LibraryBooks(library_book_id) |
| checkout_date   | DATE     | NOT NULL              | Checkout date                            |

**Purpose**: Tracks checkouts and book availability.


### Donations
Tracks book donations by users.

| Column        | Type        | Constraints           | Description                        |
|---------------|-------------|-----------------------|------------------------------------|
| donation_id   | CHAR(36)    | PRIMARY KEY           | Unique identifier for the donation |
| user_id       | CHAR(36)    | NOT NULL, FOREIGN KEY | References user(user_id)           |
| library_id    | CHAR(36)    | NOT NULL, FOREIGN KEY | References Libraries(library_id)   |
| isbn          | VARCHAR(13) | NOT NULL, FOREIGN KEY | References Books(isbn)             |
| donation_date | DATE        | NOT NULL              | Donation date                      |

**Purpose**: Manages user book donations.