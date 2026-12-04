package io.bitizens.pdf;

/**
 * BookmarkLabel is a source {@code merge} labels a file bookmark from.
 */
public enum BookmarkLabel {
    TITLE("title"),
    FILENAME("filename");

    private final String value;

    BookmarkLabel(String value) {
        this.value = value;
    }

    /**
     * @return The value Gotenberg takes.
     */
    public String value() {
        return value;
    }
}
