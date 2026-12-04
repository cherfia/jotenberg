package io.bitizens.pdf;

/**
 * TextFormat is the format {@code extract-text} writes.
 */
public enum TextFormat {
    TEXT("text"),
    MARKDOWN("markdown");

    private final String value;

    TextFormat(String value) {
        this.value = value;
    }

    /**
     * @return The value Gotenberg takes.
     */
    public String value() {
        return value;
    }
}
