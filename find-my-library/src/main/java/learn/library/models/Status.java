package learn.library.models;

public enum Status {
    AVAILABLE(1, "available"),
    NOT_AVAILABLE(2, "not available");

    private final int id;
    private final String name;

    Status(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
