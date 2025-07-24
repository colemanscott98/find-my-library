package learn.library.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private String libraryId;
    private String name;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private List<LibraryBook> libraryBooks = new ArrayList<>();

    public Library(String libraryId, String name, String address, BigDecimal latitude, BigDecimal longitude) {
        this.libraryId = libraryId; // Assign parameters to fields
        this.name = name;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public Library() { }

    public String getLibraryId() {
        return libraryId;
    }

    public void setLibraryId(String libraryId) {
        this.libraryId = libraryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public List<LibraryBook> getLibraryBooks() {
        return libraryBooks;
    }

    public void setLibraryBooks(List<LibraryBook> libraryBooks) {
        this.libraryBooks = libraryBooks;
    }
}
