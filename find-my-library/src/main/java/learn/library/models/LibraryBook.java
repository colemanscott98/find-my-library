package learn.library.models;

import java.time.LocalDate;

public class LibraryBook {
    private String libraryBookId;
    private Library library;
    private Book book;
    private Status status;
    private LocalDate addedOn;

    public LibraryBook() {}

    public LibraryBook(String libraryBookId, Library library, Book book, Status status, LocalDate addedOn) {
        this.libraryBookId = libraryBookId;
        this.library = library;
        this.book = book;
        this.status = status;
        this.addedOn = addedOn;
    }

    public String getLibraryBookId() {
        return libraryBookId;
    }

    public void setLibraryBookId(String libraryBookId) {
        this.libraryBookId = libraryBookId;
    }

    public Library getLibrary() {
        return library;
    }

    public void setLibrary(Library library) {
        this.library = library;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getAddedOn() {
        return addedOn;
    }

    public void setAddedOn(LocalDate addedOn) {
        this.addedOn = addedOn;
    }
}
