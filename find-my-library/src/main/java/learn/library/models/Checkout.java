package learn.library.models;

import java.time.LocalDate;

public class Checkout {
    private String checkoutId;
    private String appUserId;
    private LibraryBook libraryBook;
    private LocalDate checkoutDate;

    public Checkout() {}

    public Checkout(String checkoutId, String appUserId, LibraryBook libraryBook, LocalDate checkoutDate) {
        this.checkoutId = checkoutId;
        this.appUserId = appUserId;
        this.libraryBook = libraryBook;
        this.checkoutDate = checkoutDate;
    }

    public String getCheckoutId() {
        return checkoutId;
    }

    public void setCheckoutId(String checkoutId) {
        this.checkoutId = checkoutId;
    }

    public String getAppUserId() { return appUserId; }

    public void setAppUserId(String appUserId) { this.appUserId = appUserId; }

    public LibraryBook getLibraryBook() {
        return libraryBook;
    }

    public void setLibraryBook(LibraryBook libraryBook) {
        this.libraryBook = libraryBook;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public void setCheckoutDate(LocalDate checkoutDate) {
        this.checkoutDate = checkoutDate;
    }
}