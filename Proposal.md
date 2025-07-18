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

User is a outdoor library patron or admin.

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


## High Level Requirements

Manage 4-7 database tables (entities) that are independent concepts. A simple bridge table doesn't count.
MySQL for data management
Spring Boot, MVC, JDBC, Testing, React
An HTML and CSS UI that's built with React
Sensible layering and pattern choices
A full test suite that covers the domain and data layers
Must have at least 2 roles (example User and Admin)

In this section, you will outline how you plan to meet the high-level requirements of your project. For each requirement, explain the specific steps you will take, the tools or technologies you will use, and how you'll implement them to meet the project’s objectives.

Manage 4-7 Database Tables (Entities) that are Independent Concepts
Plan to meet requirement:
I will design and implement 4-7 independent database entities that represent different core concepts within the application. These entities will not simply be connected via a bridge table but will each have unique attributes and relationships to other entities. For example, I will create separate tables for users, running clubs, runs, and memberships.

MySQL for Data Management
Plan to meet requirement:
I will use MySQL as the relational database management system for storing and retrieving data. I will design the schema to ensure data integrity and optimize query performance. I’ll use Spring Data JPA with MySQL to manage the entities and perform CRUD operations.

Spring Boot, MVC, JDBC, Testing, React
Plan to meet requirement:
I will implement the backend of the application using Spring Boot, utilizing the MVC (Model-View-Controller) architecture for organizing the application structure. The JDBC will be used for database connections and data transactions. For the frontend, I will build the UI with React, ensuring it is responsive and functional. I will also write unit and integration tests to ensure that both the backend and frontend meet the application requirements.

An HTML and CSS UI Built with React
Plan to meet requirement:
I will create the user interface using React, ensuring a clean, user-friendly design with HTML and CSS. I will follow modern web development practices, including responsive design to ensure the app works on both mobile and desktop devices. The layout will be organized and intuitive for users to browse and sign up for runs.

Sensible Layering and Pattern Choices
Plan to meet requirement:
I will follow best practices for application architecture, utilizing layered design patterns. This includes separating the logic into distinct layers such as controller, service, and repository. I will ensure that the backend follows the Single Responsibility Principle and that the code is easy to maintain and scale.

A Full Test Suite that Covers the Domain and Data Layers
Plan to meet requirement:
I will implement a comprehensive test suite for the project. This will include unit tests for the domain layer (services and models) and the data layer (repositories and database interactions). I will also write integration tests to ensure that the application components work together as expected.

Must Have at Least 2 Roles (Example: User and Admin)
Plan to meet requirement:
I will implement role-based access control using Spring Security. The system will have at least two roles: User and Admin. Users will be able to sign up for runs, while admins will have privileges to create and manage runs, as well as approve or deny runner sign-ups. I will ensure the roles are securely handled through authentication and authorization.

## User Stories

In this section, you will outline how each user story will be implemented in your application. For each user story, explain the user’s goals, the actions they will take, the preconditions required for each action, and the postconditions that follow. This will help clarify how you plan to meet the functional needs of the project.

Example 

Create a Run
Goal: As a user, I want to create a run event that others can join.
Plan to meet requirement: I will design a form where users can submit a run, including details like a description, date and time, location, and the club hosting the event. Users must be logged in and have a MEMBER or ADMIN role to create a run. The run will require approval by an ADMIN if created by a MEMBER.
Precondition: User must be logged in with the MEMBER or ADMIN role.
Post-condition: If the user is a MEMBER, the run will be set to pending and will require ADMIN approval to be posted. If the user is an ADMIN, they can choose to post it immediately or keep it in a pending status.

Edit a Run
Goal: As a user, I want to edit an existing run event.
Plan to meet requirement: I will provide an edit feature that allows users to modify run details, such as the time, location, or maximum participants. Only future runs can be edited.
Precondition: User must be logged in with the MEMBER or ADMIN role. The run's date and time must be in the future.
Post-condition: If the user is a MEMBER, the run will be set to pending after edits. If the user is an ADMIN, they can choose to post the changes immediately or leave it pending.

Cancel a Run
Goal: As an ADMIN, I want to cancel a future run event.
Plan to meet requirement: I will provide a cancel feature for ADMIN users to disable a run, ensuring it no longer appears on the public-facing UI. The run’s data will remain intact, and it will only be marked as canceled.
Precondition: User must be logged in with the ADMIN role. The run’s date and time must be in the future.
Post-condition: The run is set to a canceled status and is no longer visible to the public but remains visible to admins.

Approve a Run
Goal: As an ADMIN, I want to approve or reject pending runs created by MEMBERS.
Plan to meet requirement: I will create an administrative interface where the ADMIN can view pending runs and decide whether to approve, edit, or cancel them.
Precondition: User must be logged in with the ADMIN role.
Post-condition: The run is either approved, edited, or canceled based on the admin's decision.

Browse Runs
Goal: As a user, I want to browse available runs in a format that suits me.
Plan to meet requirement: I will offer multiple browsing options: a text-based search by date and location, a calendar view to select runs, or a map view to see runs as pins. Users can filter runs based on location or date.
Precondition: None
Post-condition: None

Sign Up for a Run
Goal: As a runner, I want to sign up for a run event.
Plan to meet requirement: I will create a sign-up feature that allows users to register for a run if space is available. The system will check if the run has available slots and if the user is already registered.
Precondition: User must be logged in. The run must not be over-capacity, and the user cannot already be signed up for the run.
Post-condition: The user is successfully registered for the run.

Apply for Membership (Optional)
Goal: As a runner, I want to apply to become a member of a running club.
Plan to meet requirement: I will provide an option for runners to apply for membership with a club after attending runs. The application will be sent for approval to the club’s ADMIN.
Precondition: User must be logged in and not already a member of the club.
Post-condition: The membership status will be set to pending and await approval by an ADMIN.

Approve a Membership (Optional)
Goal: As an ADMIN, I want to approve or reject membership applications for the club.
Plan to meet requirement: I will create an administrative interface where admins can see pending membership applications and accept or reject them.
Precondition: User must be logged in with the ADMIN role.
Post-condition: The membership will either be approved or rejected, preventing the runner from reapplying multiple times if rejected.

## Learning Goal 

- What specific knowledge or skill do you aim to gain from this project that you haven’t yet learned? Why is it meaningful to you or the project?
- Describe how this new knowledge or skill will be used within the project. What specific part of the application or feature will rely on it?
- List initial resources you plan to use to understand this concept (e.g., official documentation, tutorials, or textbooks). Are there any third-party libraries or tools? Will you need an API key or extra setup?
- What challenges do you anticipate in learning and applying this skill? How do you plan to address them (e.g., experimenting, testing with dummy data, seeking mentorship)?
- How will you measure whether you have achieved your learning goal? What will the successful implementation of this skill or technology look like in your project?

Note: pick a learning goal that is both ambitious and realistic, one that will directly improve the quality of their capstone project while also pushing you to expand your skill set.

Example: 

Learning Goal: I want to learn how to integrate Google Maps into a web application.

Application: I will use Google Maps API to display the location of each run on an interactive map within the app.
Research and Resources: I’ll start with the official Google Maps API documentation and a Udemy course on map APIs in JavaScript.
Challenges: I anticipate needing to figure out how to dynamically load map locations and handle API key security. To address this, I’ll practice with dummy data first and research security best practices for frontend applications.
Success Criteria: If users can see a Google Maps widget in the app that dynamically updates with each run location, then I’ll consider this learning goal achieved.

## Class Diagram 

In this section, you will provide a visual representation of the relationships between the main classes in your application. The class diagram should illustrate how different entities in your system are connected and how they interact. It will include the classes, their attributes (fields), methods (functions), and relationships (e.g., inheritance, associations). You should focus on clearly depicting the objects and the role they play in the overall architecture of your system. The goal is to show the structure of your application in a way that makes it easy to understand how the system components are related to each other.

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


