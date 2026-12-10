package org.swingcss.config.margin;

/**
 * Immutable external spacing around a child added to a {@code FlexJPanel}.
 * The four-argument constructor follows CSS order: top, right, bottom, left.
 *
 * <p>Use {@code FlexJPanel.add(component, margin)} to add the margin to the
 * child's outer size so that Flexbox accounts for it during layout.</p>
 */
public final class MarginConfig {
    private final int top;
    private final int right;
    private final int bottom;
    private final int left;

    /** Applies the same non-negative margin on every side. */
    public MarginConfig(int all) {
        this(all, all, all, all);
    }

    /**
     * Creates an external margin using CSS side order.
     *
     * @param top top margin in pixels
     * @param right right margin in pixels
     * @param bottom bottom margin in pixels
     * @param left left margin in pixels
     * @throws IllegalArgumentException if any value is negative
     */
    public MarginConfig(int top, int right, int bottom, int left) {
        if (top < 0 || right < 0 || bottom < 0 || left < 0) {
            throw new IllegalArgumentException("Margins must be zero or positive");
        }
        this.top = top;
        this.right = right;
        this.bottom = bottom;
        this.left = left;
    }

    /** @return top margin in pixels */
    public int getTop() { return top; }

    /** @return right margin in pixels */
    public int getRight() { return right; }

    /** @return bottom margin in pixels */
    public int getBottom() { return bottom; }

    /** @return left margin in pixels */
    public int getLeft() { return left; }
}
