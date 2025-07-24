package learn.library.models;

import java.time.LocalDate;

public class Donation {
    private String donationId;
    private String appUserId;
    private String libraryId;
    private String isbn;
    private LibraryBook libraryBook;
    private LocalDate donationDate;

    public Donation() {}

    public Donation(String donationId, String appUserId, String libraryId, String isbn, LibraryBook libraryBook, LocalDate donationDate) {
        this.donationId = donationId;
        this.appUserId = appUserId;
        this.libraryId = libraryId;
        this.isbn = isbn;
        this.libraryBook = libraryBook;
        this.donationDate = donationDate;
    }

    public String getDonationId() {
        return donationId;
    }

    public void setDonationId(String donationId) {
        this.donationId = donationId;
    }

    public String getAppUserId() {
        return appUserId;
    }

    public void setAppUserId(String appUserId) {
        this.appUserId = appUserId;
    }

    public String getLibraryId() {
        return libraryId;
    }

    public void setLibraryId(String libraryId) {
        this.libraryId = libraryId;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public LibraryBook getLibraryBook() {
        return libraryBook;
    }

    public void setLibraryBook(LibraryBook libraryBook) {
        this.libraryBook = libraryBook;
    }

    public LocalDate getDonationDate() {
        return donationDate;
    }

    public void setDonationDate(LocalDate donationDate) {
        this.donationDate = donationDate;
    }
}
