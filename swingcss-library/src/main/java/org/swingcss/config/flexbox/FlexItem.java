package org.swingcss.config.flexbox;

/** Sizing rules for one child along the main axis of its flex container. */
public final class FlexItem {
    private final int basis;
    private final int grow;
    private final int shrink;
    private final int minimum;
    private final int maximum;

    private FlexItem(int basis, int grow, int shrink, int minimum, int maximum) {
        if (minimum < 0 || maximum < minimum || basis < minimum || basis > maximum
                || grow < 0 || shrink < 0) {
            throw new IllegalArgumentException("Expected 0 <= minimum <= basis <= maximum and non-negative weights");
        }
        this.basis = basis;
        this.grow = grow;
        this.shrink = shrink;
        this.minimum = minimum;
        this.maximum = maximum;
    }

    /** Reserves a fixed number of pixels on the main axis. */
    public static FlexItem fixed(int pixels) {
        return new FlexItem(pixels, 0, 0, pixels, pixels);
    }

    /** Shares the remaining space equally with other fill items. */
    public static FlexItem fill() {
        return sized(0, 1, 0, 0, Integer.MAX_VALUE);
    }

    /** Sets a starting size, growth and shrink weights, and size limits in pixels. */
    public static FlexItem sized(int basis, int grow, int shrink, int minimum, int maximum) {
        return new FlexItem(basis, grow, shrink, minimum, maximum);
    }

    public int getBasis() { return basis; }
    public int getGrow() { return grow; }
    public int getShrink() { return shrink; }
    public int getMinimum() { return minimum; }
    public int getMaximum() { return maximum; }
}
