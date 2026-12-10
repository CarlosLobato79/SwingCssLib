package org.swingcss.config.border;

import java.awt.Color;
import java.util.Objects;

/** Immutable border settings shared by SwingCSS controls and containers. */
public final class BorderConfig {
    private final int radius;
    private final Color color;
    private final int width;

    public BorderConfig(int radius, Color color, int width) {
        if (radius < 0) throw new IllegalArgumentException("Border radius must be zero or positive");
        if (width < 0) throw new IllegalArgumentException("Border width must be zero or positive");
        this.radius = radius;
        this.color = Objects.requireNonNull(color, "color");
        this.width = width;
    }

    public int getRadius() { return radius; }
    public Color getColor() { return color; }
    public int getWidth() { return width; }
}
