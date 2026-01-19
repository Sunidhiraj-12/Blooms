package in.coadingage.blooms.models;

public enum Status {
    PUBLISHED("Published"),
    INREVIEW("In Review"),
    REJECTED("Rejected");

    private final String displayName;

    Status(String displayName) {
        this.displayName = displayName;
    }

    // getter
    public String getDisplayName() {
        return displayName;
    }
}