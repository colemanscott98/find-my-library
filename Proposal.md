# Find My Library

## Problem Statement

Outdoor libraries have been a way that people in a community can exchange, donate, or find new books in a specified location for free. Not all outdoor libraries have a wide variety of books and might need some kind of way to know what books are in said library. This can make it difficult for someone looking for a specific kind of books or if they wanted to donate a collection it could be hard not knowing how filled the libraries currently are. 

## Technical Solution

Create an application that displays nearby outdoor libraries and lets users donate and checkout books from them.

### Scenario Mary

Mary lives in a nice suburb but there are no libraries nearby and she want to pick up something random to read. She uses Find My Library to see what outdoor libraries are near her and what books they have. She sees a book she finds interesting, using the app finds the nearby outdoor library and checkout out the book she saw, then goes home and enjoys her new reading experience. 

### Scenario Michael

Michael is an avid reader of many books, but lately many of the books he read in the past are taking up space and collecting dust. He looks on the outdoor library app and see what outdoor libraries are in need of some books and goes around making donations to some outdoor locations. 

## Glossary

- Outdoor Library
    - An outdoor library that has a collection of books that users can donate or checkout.
- User
    - A reader or someone looking to read a book from a outdoor library.
- Admin
    - A user with an administration role. They have more resposibilities and powers than users. All admins are users but not all usres are admins.
- Checkout
    - Removal of a book from an outdoor library by a user.
- Donate
    - The addition of a book to an outdoor library by a user.          

## High-level Requirements

Manage 4-7 Database Tables (Entities) that are Independent Concepts

Plan to meet requirement:
Implement five core entities (user, role, libraries, books, status) with unique attributes and relationships, 
using user_role and library_books as bridge tables, and checkouts and donations for interactions. 
Define the schema in MySQL with UUIDs for most IDs and foreign keys for integrity. 
Use Spring Data JDBC to manage entities.

MySQL for Data Management

Plan to meet requirement:
Use MySQL to store data, with a schema optimized for integrity and performance using foreign keys and indexes. 
Configure Spring Data JDBC for efficient database access.

Spring Boot, MVC, JDBC, Testing, React

Plan to meet requirement:
Develop the backend with Spring Boot using MVC, with Spring Data JDBC for database interactions. 
Build a React frontend for the UI, connected via REST APIs. Test backend with JUnit.

An HTML and CSS UI Built with React

Plan to meet requirement:
Create a responsive React UI with HTML and CSS, utilizing Bootstrap for styling. Including visual components for browsing 
libraries, viewing books, checking and donating books. Integrate Google Maps API for library locations.

Sensible Layering and Pattern Choices

Plan to meet requirement:
Use a layered architecture with controllers, services, and repositories in Spring Boot. Organize React components for
reusability.

A Full Test Suite that Covers the Domain and Data Layers

Plan to meet requirement:
Develop unit tests for services and repositories using JUnit and Mockito in Java. Manual testing for React UI components.

Must Have at Least 2 Roles (User and Admin)

Plan to meet requirement:
Implement user accessing with Spring Security, defining "USER" and "ADMIN" roles in role table. Restrict library creation
to "ADMIN" and allow "USER" to check out/donate books. Store assignments in user_role.

### Admin Can

- Create outdoor libraries.
- Remove libraries.
- Update libraries.
- Display all nearby libraries and check in/ checkout information.

### User Can

- Add a book to outdoor libraries.
- Update libraries by checking out a book.
- Remove a book from a libary.
- Display all nearby libraries.

## Libraries

### Data

- **UserId**: Unique Id for the library.
- **Name**: Name of library.
- **Address**: determines if the panel is installed with sun-tracking hardware.
- **Latitude**: used to help find axact location of library.
- **Longitude**:  used to help find axact location of library.
- **libraryBooks**: Books that are present in teh libary.

### Validation

- **UserId**: Required.
- **Name**: Required.
- **Address**: Required.
- **Latitude**: Required.
- **Longitude**: Required.
- **libraryBooks**: Can be null.

## User

### Data

- **UserId**: unique identifier for the user.
- **Username**: name that identifies the user.
- **Password**: user password.
- **Email**: email of teh user, can be used for identification.
- **Disabled**: determines if the user is disabled or not.
- **Roles**: determines what role the user is.
- **Checkouts**: show list of checkouts the user has done.
- **Donations**: show list of donations the user has done.

### Validation

- **UserId**: required.
- **Username**: required.
- **Password**: required.
- **Email**: required.
- **Disabled**: required.
- **Roles**: required.
- **Checkouts**: can be empty.
- **Donations**: can be empty.

## Book

### Data

- **BookId**: unique id for book.
- **Title**: title of the book.
- **Author**: name of the person who wrote the book.
- **Publisher**: publisher of the book.
- **PublishYear**: the year the book was published.
- **Genre**: the subject of the book.
- **Description**: a summary of the book.


### Validation

- **BookId**: Required.
- **Title**: Required.
- **Author**: Required.
- **Publisher**: Not Required.
- **PublishYear**: Not required.
- **Genre**: Not required.
- **Description**: Not required.

## Technical Requirements

- React project.
- Has, data and service layers with controllers making request.
- Has sql files and database for production and testing.
- Implements Google Maps api.
- Implements Google Books api.
- Global exception handling.
- Reusable react parts.
- User login and authentification.
- Repository, service and controller classes happy and unhappy paths are tested.
- Happy and unhappy HTTP request to verifycalls work.
- App is hosted on AWS.

## Package/Class Overview

```
├───client
|     index.html
|     main.js
|     README.md
├───server
    ├───sql
    |            library-schema-prod.sql
    |            library-schema-test.sql
    └───src
        ├───main
        │   └───java
        │       └───learn
        │           └───library
        │               │   App.java                      -- app entry point
        │               │
        │               ├───data
        |               |    └───mappers
        |               |           BookMapper.java  -- mapper for book 
        |               |           LibraryMapper.java     -- mapper for library
        |               |           UserMapper.java     -- mapper for user 
        |               | 
        |               | 
        │               │       DataException.java        -- data layer custom exception
        │               │       BookJdbcTemplateRepository.java  -- concrete repository
        │               │       BookRepository.java      -- repository interface
        │               │       LibraryJdbcTemplateRepository.java
        │               │       LibraryRepository.java
        │               │       UserJdbcTemplateRepository.java
        │               │       UserRepository.java
        │               │
        │               ├───domain
        │               │       BookResult.java          -- domain result for handling success/failure
        │               │       BookService.java         -- panel validation/rules
        │               │       LibraryResult.java          -- domain result for handling success/failure
        │               │       LibraryService.java         -- panel validation/rules
        │               │       UserResult.java          -- domain result for handling success/failure
        │               │       UserService.java         -- panel validation/rules
        │               │
        │               ├───models
        │               │       Book.java             -- book model
        │               │       Library.java           -- library model
        │               │       User.java             -- user model
        │               │       Status.java             -- enum representing status 
        │               │
        │               └───controllers
        │                       BookController.java           -- controller
        │                       LibraryController.java           -- UI controller
        │                       UserController.java           -- UI controller
        │
        └───test
            └───java
                └───learn
                    └───library
                        ├───controllers
                        │       LibraryControllerTest.java  -- LibraryController test
                        │       BookControllerTest.java     -- BookController test
                        │       UserControllerTest.java     -- UserController test
                        ├───data
                        │       BookJdbcTemplateTest.java    -- BookJdbcTemplateTest tests
                        │       LibraryJdbcTemplateTest.java    -- LibraryJdbcTemplateTest tests
                        │       UserJdbcTemplateTest.java    -- UserJdbcTemplateTest tests
                        │
                        └───domain
                                 BookServiceTest.java           -- BookService tests
                                 LibraryServiceTest.java           -- LibraryService tests
                                 UserServiceTest.java           -- UserService tests

```

## Steps

1. Create React App
2. Create A Maven project
3. Add jUnit 5, Jupiter, as a Maven dependency and refresh Maven
4. Create packages.
5. Add sql schemas.
6. Create models.
7. Create status enum.
8. Create data layer's `DataException`
9. Create data layer repositories.
10. Create data layer Jdbc templates.
    * create help mappers in each template.
    * add testing.
11. Create domain layer services.
    * create validations.
    * add testing.
12. Create controllers.
    * add testing.
13. Create http request to test data.
14. Create main.js and add routes.
15. Implement routes and create reusable parts.
16. Implement Google Maps api
19. Implement Google Book api
20. Create user login and authentification.
21. Create and refine UI.
22. Host react app on AWS.
23. Tweak UI and make sure all functionality works.
24. Work on bug fixes.

## Class List 

In this section, you will list all the classes that are part of your application. For each class, provide a brief description of its role in the system, and then include a list of methods and fields. The methods should describe what the class is capable of (e.g., creating a run, deleting a membership, etc.), while the fields represent the data it stores (e.g., a user’s name, a run’s date). This will give a comprehensive overview of your application’s components and their functionality. Be sure to include any constructors and important logic for each class to fully describe how it operates.

Models
- AppUser
    - String userId (using a UUID)
    - String username
    - String password
    - String email
    - boolean disabled
    - List<String> roles
    - List<Checkout> checkouts
    - List<Donation> donations
- Library
    - String libraryId (using a UUId)
    - String name
    - String address
    - double latitude
    - double longitude
    - List<LibraryBook> libraryBooks
- Book
    - String bookId (using UUID)
    - String title
    - String author
    - String publisher
    - int publishYear
    - String genre
    - String description
- LibraryBooks
    - String libraryBookId (using UUID)
    - Book book
    - Status status
- Checkout
    - String checkoutId (using UUID)
    - LibraryBook libraryBook
    - LocalDate checkoutDate
- Donation
    - String donationId (using UUID)
    - LibraryBook book
    - LocalDate donationDate
- Status (Enum)
    - AVAILABLE, NOT_AVAILABLE
Data
- AppUserRepository Interface
    - AppUser findByUsername(String username) gets user by username
    - AppUser addUser(AppUser user) adds a user
    - boolean updateUser(AppUser user) updates a user
    - boolean deleteUser(String username) deletes a user
- AppUserJdbcTemplateRepository implements AppUserRepository
    - Implements override methods
    - accepts a JdbcTemplate in its constructor
    - AppUser UserMapper(ResultSet rs, int rowId) maps a result set to an AppUser
    - void updateRoles(AppUser user) updates the roles table with the data from the user
    - List<String> getRolesByUserID(String userId) gets the role data from the database for a user with the specified ID
- BookRepository interface
    - Book findByID(String bookId) gets a book with the specified ID
    - Book add(Book book) adds a book to the database
    - boolean update(Book book) updates a book in the database
    - boolean deleteById(String bookId) deletes a book from the database
- BookJdbcTemplateRepository implements BookRepository
    - Implements override methods
    - accepts a JdbcTemplate in its constructor
    - Book bookMapper(ResultSet rs, int rowId) maps a result set to a Book
- LibraryBookRepository interface
    - LibraryBook findByLibrary(String libraryId) gets all library books from a specific library
    - LibraryBook findByID(String libraryBookId) gets a library book with the specified ID
    - LibraryBook add(LibraryBook libraryBook) adds a library book to the database
    - boolean update(LibraryBook libraryBook) updates a library book in the database
    - boolean deleteById(String libraryBookId) deletes a library book from the database
- LibraryBookJdbcTemplateRepository implements BookRepository
    - Implements override methods
    - accepts a JdbcTemplate in its constructor
    - LibraryBook libraryBookMapper(ResultSet rs, int rowId) maps a result set to a Book


## Task List with estimated compeletion times 

In this section, you will provide a detailed breakdown of the tasks required to complete your project (any task over 4 hours must be broken down further). List each task involved in building and implementing the system, from setting up the database to creating the UI and testing the functionality. For each task, estimate how much time you expect it to take to complete, based on its complexity. This will help you manage your time and ensure that the project stays on track. Tasks should be organized logically, and you should be as detailed as possible, covering all the components required for your application.


