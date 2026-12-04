package io.bitizens.pdf;

/**
 * StampPosition places a stamp against the page as a viewer shows it; {@code x} and {@code y} then move it right and up from there. Needs Gotenberg 9.4 or later.
 */
public enum StampPosition {
    CENTER("center"),
    TOP_LEFT("top-left"),
    TOP("top"),
    TOP_RIGHT("top-right"),
    LEFT("left"),
    RIGHT("right"),
    BOTTOM_LEFT("bottom-left"),
    BOTTOM("bottom"),
    BOTTOM_RIGHT("bottom-right");

    private final String value;

    StampPosition(String value) {
        this.value = value;
    }

    /**
     * @return The value Gotenberg takes.
     */
    public String value() {
        return value;
    }
}
