# Find My Library

## Problem Statement

Outdoor libraries have been a way that people in a community can exchange, donate, or find new books in a specified location for free. Not all outdoor libraries have a wide variety of books and might need some kind of way to know what books are in said library. This can make it difficult for someone looking for a specific kind of books or if they wanted to donate a collection it could be hard not knowing how filled the libraries currently are. 

## Technical Solution

Create an application that displays nearby outdoor libraries and lets users donate and checkout books from them.

### Scenario Mary

Mary lives in a nice suburb but there are no libraries nearby, and she wants to pick up something random to read. She uses Find My Library to see what outdoor libraries are near her and what books they have. She sees a book she finds interesting, using the app finds the nearby outdoor library and checkout out the book she saw, then goes home and enjoys her new reading experience. 

### Scenario Michael

Michael is an avid reader of many books, but lately many of the books he read in the past are taking up space and collecting dust. He looks on the outdoor library app and see what outdoor libraries are in need of some books and goes around making donations to some outdoor locations. 

## Glossary

- Outdoor Library
    - An outdoor library that has a collection of books that users can donate or checkout.
- User
    - A reader or someone looking to read a book from an outdoor library.
- Admin
    - A user with an administration role. They have more responsibilities and powers than users. All admins are users but not all uses are admins.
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
- **Address**: Address of library.
- **Latitude**: Used to help find exact location of library.
- **Longitude**:  Used to help find exact location of library.
- **libraryBooks**: Books that are present in the library.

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
- **Email**: email of the user, can be used for identification.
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
- Has sql scripts and database for production and testing.
- Database migration scripts
- Implements Google Maps api.
- Implements Google Books api.
- Global exception handling.
- Reusable react parts.
- User login and authentification.
- Repository, service and controller classes happy and unhappy paths are tested.
- Happy and unhappy HTTP request to verify calls work.
- App is hosted on AWS.
- Setup and use docker to host.
- Task list with time estimates.
- Configure environment to run cohesively. 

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
        │               │       DataException.java        -- data layer custom exception
        │               │       BookJdbcTemplateRepository.java  -- concrete repository
        │               │       BookRepository.java      -- repository interface
        │               │       LibraryJdbcTemplateRepository.java
        │               │       LibraryRepository.java
        │               │       AppUserJdbcTemplateRepository.java
        │               │       AppUserRepository.java
        |               |       LibraryBookJdbcTemplateRepository.java
        │               │       LibraryBookRepository.java
        |               |       CheckoutJdbcTemplateRepository.java
        │               │       CheckoutRepository.java
        |               |       DonationJdbcTemplateRepository.java
        |               |       DonationRepository.java
        |               |       LibraryRepository.java
        |               |       LibraryJdbcTemplateRepository.java
        |               |       Mappers.java
        │               │
        │               ├───domain
        │               │       BookService.java         --  validation/rules
        │               │       LibraryService.java         --  validation/rules
        │               │       Result<T>.java          -- domain result for handling success/failure
        │               │       AppUserService.java         --  validation/rules
        |               |       LibraryBookService.java
        |               |       CheckoutService.java
        |               |       DonationService.java
        │               │
        │               ├───models
        │               │       Book.java             -- book model
        │               │       Library.java           -- library model
        │               │       AppUser.java             -- user model
        │               │       Status.java             -- enum representing status 
        |               |       LibraryBook.java
        |               |       Checkout.java
        |               |       Donation.java
        │               │
        │               ├───controllers
        │               |       BookController.java           
        │               |       LibraryController.java           
        │               |       AppUserController.java           
        |               |       LibraryBookController.java
        |               |       DonationController.java
        |               |       CheckoutController.java
        |               |       
        |               |
        │               └─── security
        |                       JwtConverter
        |                       JwtRequestFilter
        |                       SecurityConfig
        └───test
            └───java
                └───learn
                    └───library
                        ├───data
                        │       BookJdbcTemplateTest.java    -- BookJdbcTemplateTest tests
                        │       LibraryJdbcTemplateTest.java    -- LibraryJdbcTemplateTest tests
                        │       AppUserJdbcTemplateTest.java    -- UserJdbcTemplateTest tests
                        |       LibraryBookJdbcTemplateTest.java
                        |       DonationJdbcTemplateTest.java
                        |       CheckoutJdbcTemplateTest.java
                        │
                        └───domain
                                 BookServiceTest.java           -- BookService tests
                                 LibraryServiceTest.java           -- LibraryService tests
                                 AppUserServiceTest.java           -- UserService tests
                                 LibraryBookServiceTest
                                 DonationServiceTest
                                 CheckoutServiceTest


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

### Models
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
    - String isbn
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
### Data
- AppUserRepository Interface
    - AppUser findByUsername(String username) gets user by username
    - AppUser addUser(AppUser user) adds a user
    - boolean updateUser(AppUser user) updates a user
    - boolean deleteUser(String username) deletes a user
- AppUserJdbcTemplateRepository implements AppUserRepository
    - Implements override methods
    - accepts a JdbcTemplate in its constructor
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
- LibraryBookRepository interface
    - LibraryBook findByLibrary(String libraryId) gets all library books from a specific library
    - LibraryBook findByID(String libraryBookId) gets a library book with the specified ID
    - LibraryBook add(LibraryBook libraryBook) adds a library book to the database
    - boolean update(LibraryBook libraryBook) updates a library book in the database
    - boolean deleteById(String libraryBookId) deletes a library book from the database
- LibraryBookJdbcTemplateRepository implements LibraryBookRepository
    - Implements override methods
    - accepts a JdbcTemplate in its constructor
- LibraryRepository interface
    - LibraryBook findAll(String libraryId) gets all libraries
    - Library findByID(String libraryBookId) gets a library with the specified ID
    - Library add(LibraryBook libraryBook) adds a library to the database
    - boolean update(LibraryBook libraryBook) updates a library in the database
    - boolean deleteById(String libraryBookId) deletes a library from the database
- LibraryJdbcTemplateRepository implements LibraryRepository
    - Implements override methods
    - accepts a JdbcTemplate in its constructor
- CheckoutRepository interface
    - Checkout findByUser(String userId) gets all checkouts from a specific user
    - Checkout findByID(String checkoutId) gets a checkout with the specified ID
    - Checkout add(Checkout checkout) adds a checkout to the database
    - boolean update(Checkout checkout) updates a checkout in the database
    - boolean deleteById(String checkoutId) deletes a checkout from the database
- CheckoutJdbcTemplateRepository implements CheckoutRepository
    - Implements override methods
    - accepts a JdbcTemplate in its constructor
- DonationRepository interface
    - Donation findByUser(String userId) gets all donations from a specific user
    - Donation findByID(String donationId) gets a donation with the specified ID
    - Donation add(Donation donation) adds a donation to the database
    - boolean update(Donation donation) updates a donation in the database
    - boolean deleteById(String donationId) deletes a checkout from the database
- DonationJdbcTemplateRepository implements BookRepository
    - Implements override methods
    - accepts a JdbcTemplate in its constructor
- DataException
    - Custom data exception
- Mappers 
    - AppUser UserMapper(ResultSet rs, int rowId) maps a result set to an AppUser
    - Book bookMapper(ResultSet rs, int rowId) maps a result set to a Book
    - LibraryBook libraryBookMapper(ResultSet rs, int rowId) maps a result set to a LibraryBook
    - Library libraryMapper(ResultSet rs, int rowId) maps a result set to a LibraryBook
    - Donation donationMapper(ResultSet rs, int rowId) maps a result set to a Donation
    - Checkout checkoutMapper(ResultSet rs, int rowId) maps a result set to a Checkout  
     
### Service
- Result<T>
    - Fields (w/getters and setters)
    - T payload - object to attach to result if successful
    - List<String> errorMessages - any error messages generated
    - boolean isSuccess() - checks if any error messages are present
    - void addMessage(String message) - adds message to error message list
- AppUserService
    - AppUserRepository userRepository (injected through constructor)
    - PasswordEncoder encoder (injected through constructor)
    - AppUser findByUsername(String username) gets user by username
    - Result<AppUser> addUser(AppUser user) adds a valid user and returns a result with the added user as payload or returns a result with error messages
    - Result<AppUser> updateUser(AppUser user) updates a valid user and returns a result with any generated error messages
    - boolean deleteUser(String username) deletes a user, returns true if deleted and false otherwise
    - List<Donation> getDonations gets the associated donations from the donationRepository to attach to the user
    - List<Checkout> getCheckouts gets the associated checkouts from the checkoutRepository to attach to the user
    - Result<AppUser> validate(AppUser) validates the user and attaches any generated error messages
- BookService
    - BookRepository repository (injected through constructor)
    - Book findById(String bookId) gets a book by its ID
    - Result<Book> addBook(Book book) adds a valid book and returns a result with the added book as payload or returns a result with error messages
    - Result<Book> updateBook(Book book) updates a valid book and returns a result with any generated error messages
    - boolean deleteBookById(String bookId) deletes a book, returns true if deleted and false otherwise
- LibraryBookService
    - LibraryBookRepository libraryBookRepository (injected through constructor)
    - List<LibraryBook> findByLibrary(String libraryBookId) gets a list of library books associated with a library
    - LibraryBook findById(String libraryBookId) gets a library book by its ID
    - Result<LibraryBook> addLibraryBook(LibraryBook libraryBook) adds a valid library book and returns a result with the added LibraryBook as payload or returns a result with error messages
    - Result<LibraryBook> updateLibraryBook(LibraryBook libraryBook) updates a valid library book and returns a result with any generated error messages
    - boolean deleteLibraryBookById(String libraryBookId) deletes a library book, returns true if deleted and false otherwise
- LibraryService
    - LibraryRepository libraryRepository (injected through constructor)
    - List<Library> findAll() - gets all libraries
    - Library findById(String libraryId) - gets a library by ID with attached LibraryBooks
    - Result<Library> addLibrary(Library library) adds a valid library and returns a result with the added library as payload or returns a result with error messages
    - Result<Library> updateLibrary(Library library) updates a valid library and returns a result with any generated error messages
    - boolean deleteLibraryById(String libraryId) deletes a library, returns true if deleted and false otherwise
- CheckoutService
    - CheckoutRepository checkoutRepository (injected through constructor)
    - Checkout findByUser(String userId) gets all checkouts from a specific user
    - Checkout findByID(String checkoutId) gets a checkout with the specified ID
    - Result<Checkout> add(Checkout checkout) adds a valid checkout to the database, returns a result with the added checkout as payload or any generated error messages
    - Result<Checkout> update(Checkout checkout) updates a valid checkout and returns a result with any generated error messages
    - boolean deleteById(String checkoutId) deletes a checkout, returns true if deleted and false otherwise
- DonationService
    - DonationRepository donationRepository (injected through constructor)
    - Donation findByUser(String userId) gets all donations from a specific user
    - Donation findByID(String donationId) gets a donation with the specified ID
    - Result<Donation> add(Donation donation) adds a valid donation to the database, returns a result with the added donation as payload or any generated error messages
    - Result<Donation> update(Donation donation) updates a valid donation and returns a result with any generated error messages
    - boolean deleteById(String donationId) deletes a donation, returns true if deleted and false otherwise
### Controllers
- AppUserController
    - AuthenticationManager authenticationManager - inject through constructor
    - JwtConverter converter - inject through constructor
    - AppUserService appUserService - inject through constructor
    - GET AppUser findByUsername()
    - POST ResponseEntity<AppUser> authenticate(@RequestBody Map<String, String> credentials) 
    - POST ResponseEntity<Void> addUser(@RequestBody AppUser user)
    - PUT ResponseEntity<Void> updateUser(@PathVariable String userId, @RequestBody AppUser)
    - DELETE deleteUser(@PathVariable String userId)
- BookController
    - BookService - inject through constructor
    - GET Book findById(@PathVariable String bookId)
    - POST ResponseEntity<Book> addBook(@RequestBody Book book)
    - PUT ResponseEntity<Void> updateBook(@PathVariable String bookId, @RequestBody book)
    - DELETE ResponseEntity<Void> deleteBookById(@PathVariable String bookId)
- LibraryBookController
    - LibraryBookService - inject through constructor
    - GET LibraryBook findById(@PathVariable String libraryBookId)
    - GET List<LibraryBook> findByLibrary(@PathVariable String libraryId)
    - POST ResponseEntity<LibraryBook> addLibraryBook(@RequestBody LibraryBook libraryBook)
    - PUT ResponseEntity<Void> updateLibraryBook(@PathVariable String libraryBookId, @RequestBody libraryBook)
    - DELETE ResponseEntity<Void> deleteLibraryBookById(@PathVariable String libraryBookId)
- LibraryController
    - LibraryService - inject through constructor
    - GET Library findById(@PathVariable String libraryId)
    - POST ResponseEntity<Library> addLibrary(@RequestBody Library library)
    - PUT ResponseEntity<Void> updateLibrary(@PathVariable String libraryId, @RequestBody library)
    - DELETE ResponseEntity<Void> deleteLibraryById(@PathVariable String libraryId)
- CheckoutController
    - CheckoutService - inject through constructor
    - GET Checkout findById(@PathVariable String checkoutId)
    - Get List<Checkout> findByUser(@PathVariable String userId)
    - POST ResponseEntity<Checkout> addCheckout(@RequestBody Checkout checkout)
    - PUT ResponseEntity<Void> updateCheckout(@PathVariable String checkoutId, @RequestBody checkout)
    - DELETE ResponseEntity<Void> deleteCheckoutById(@PathVariable String checkoutId)
- DonationController
    - DonationService - inject through constructor
    - GET Donation findById(@PathVariable String donationId)
    - Get List<Donation> findByUser(@PathVariable String userId)
    - POST ResponseEntity<Donation> addDonation(@RequestBody Donation donation)
    - PUT ResponseEntity<Void> updateDonation(@PathVariable String donationId, @RequestBody donation)
    - DELETE ResponseEntity<Void> deleteDonationById(@PathVariable String donationId)
### Security
- SecurityConfig extends WebSecurityConfigurerAdapter
    - Bean AuthenticationManager authenticationManager - gets an AuthenticationManager bean
    - void configure(HttpSecurity http) - configures security
    - Bean PasswordEncoder getEncoder() - gets a PasswordEncoder bean
- JwtRequestFilter
    - JwtConverter converter (injected into constructor)
    - void doFilterInternal (HttpServletRequest request, HttpServletResponse response, FilterChain chain) 
- JwtConverter
    - Key key - use HS26 algorithm
    - String issuer
    - int EXPIRATION_MINUTES - set expiration time
    - int EXPIRATION_MILLIS - convert to milliseconds
    - String getTokenFromUser(AppUser user)
    - String getUserFromToken(String token)

## Task List Breakdown

### Infrastructure
* Add Spring DI to the project (.5 hours)
* Docker setup and configuration (.5 hours)
* Set up MySQL database and schema (1 hour)
* Set up maven (.2 hours)
    * Setup pom file with needed maven, junit, and spring dependencies    

### Backend Development
* Create models (.5 hour)
* Create DataException (.5 hour)
* Build JDBC repositories in data layer (2 hours)
    * Adds JdbcTemplates
    * Adds needed repositories
* Add REST controllers and mappers (1 hour)
* Add mapper helper methods for repositories (1 hour)
* Build the service layer (2 hours)
    * Add required validations
    * Add Result<T> for services.
* Add unit tests (2 hours)
    * Test for Controller 
* Implement Security and JWT implementation (2 hours)

### Frontend Development
* Create React app and set up components (1 hour)
* Create and design layout for UI (2 hours)
* Breakdown and create reusable components for main.js (2 hours)
    * Implement with routes to make main.js succinct
* Integrate Google Maps (1 hour)
    * Add to needed components
* Integrate Google Books (1 hour)
* Add Routes to Main.js (.5 hours)
* Implement role-based UI (2 hours)

### Integration & Testing
* Write unit tests (2 hours)
    * For data, service and controllers
* Write backend integration tests (3 hours)
    * Test REST endpoints
* Set Up Google Books API (1 hour)
* Host app on AWS (1 hour)
* End-to-end testing (1 hour) 
* Bug fixes (2 hours)
* Polish and dry run (2.5 hours)
    * Refine UI, ensure consistent styling, and practice presentation

### Final Deliverables
* Prepare presentation (4–6 slides) (2 hours)
  * Create slides covering team members, our programming history, and project overview (features, schema, tech stack)
*Finalize deliverables** (2 hours)
  * Ensure source code, schema script, seed data, setup instructions, and test suite are complete and error-free

### Expected Timeline 
**Monday**: Infrastructure, models, DataException, start repositories and UI setup 
**Tuesday**: Complete repositories, services, controllers, UI components, and Google integrations
**Wednesday**: Finish security, UI routing, role-based UI, and testing, feature freeze by 5:00 PM
**Thursday (AM)**: Bug fixes
**Thursday (PM)**: Polish, dry run, finalize deliverables

## Roles

### Front End
* Tomas Ponce
* Coleman Scott

### Back End
* Roy Duran
* Jacob Swihart



