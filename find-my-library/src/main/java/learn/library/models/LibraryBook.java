package learn.library.models;

public class LibraryBook {
    private int libraryBookId;
    private Book book;
    private Status status;

    public int getLibraryBookId() {
        return libraryBookId;
    }

    public void setLibraryBookId(int libraryBookId) {
        this.libraryBookId = libraryBookId;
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
}
