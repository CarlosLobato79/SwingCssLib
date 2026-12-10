package org.swingcss.style;

import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.config.border.BorderConfig;

import java.awt.Color;
import java.awt.Insets;
import java.util.Objects;

/**
 * Immutable visual style shared by SwingCSS controls.
 *
 * <pre>{@code
 * ComponentStyle style = ComponentStyle.builder()
 *     .padding(new PaddingConfig(10, 16))
 *     .borderRadius(10)
 *     .border(new Color(210, 215, 220), 1)
 *     .background(Color.WHITE)
 *     .hover(new Color(0, 150, 95), Color.WHITE)
 *     .build();
 * CssButton button = new CssButton("Pagar", style);
 * }</pre>
 */
public final class ComponentStyle {
    private final Insets padding;
    private final BorderConfig border;
    private final Color background;
    private final Color foreground;
    private final Color placeholderForeground;
    private final Color hoverBackground;
    private final Color hoverForeground;
    private final Color pressedBackground;
    private final Color disabledBackground;
    private final Color disabledForeground;
    private final Color focusBorderColor;

    private ComponentStyle(Builder builder) {
        this.padding = copy(builder.padding);
        this.border = builder.border;
        this.background = builder.background;
        this.foreground = builder.foreground;
        this.placeholderForeground = builder.placeholderForeground;
        this.hoverBackground = builder.hoverBackground;
        this.hoverForeground = builder.hoverForeground;
        this.pressedBackground = builder.pressedBackground;
        this.disabledBackground = builder.disabledBackground;
        this.disabledForeground = builder.disabledForeground;
        this.focusBorderColor = builder.focusBorderColor;
    }

    public static Builder builder() { return new Builder(); }

    public Builder toBuilder() {
        return new Builder()
                .padding(padding)
                .border(border)
                .background(background)
                .foreground(foreground)
                .placeholderForeground(placeholderForeground)
                .hover(hoverBackground, hoverForeground)
                .pressedBackground(pressedBackground)
                .disabled(disabledBackground, disabledForeground)
                .focusBorderColor(focusBorderColor);
    }

    public Insets getPadding() { return copy(padding); }
    public BorderConfig getBorder() { return border; }
    public int getBorderRadius() { return border.getRadius(); }
    public int getBorderWidth() { return border.getWidth(); }
    public Color getBackground() { return background; }
    public Color getForeground() { return foreground; }
    public Color getPlaceholderForeground() { return placeholderForeground; }
    public Color getBorderColor() { return border.getColor(); }
    public Color getHoverBackground() { return hoverBackground; }
    public Color getHoverForeground() { return hoverForeground; }
    public Color getPressedBackground() { return pressedBackground; }
    public Color getDisabledBackground() { return disabledBackground; }
    public Color getDisabledForeground() { return disabledForeground; }
    public Color getFocusBorderColor() { return focusBorderColor; }

    public Color backgroundFor(boolean enabled, boolean hovered, boolean pressed) {
        if (!enabled && disabledBackground != null) return disabledBackground;
        if (pressed && pressedBackground != null) return pressedBackground;
        if (hovered && hoverBackground != null) return hoverBackground;
        return background;
    }

    public Color foregroundFor(boolean enabled, boolean hovered) {
        if (!enabled && disabledForeground != null) return disabledForeground;
        if (hovered && hoverForeground != null) return hoverForeground;
        return foreground;
    }

    public Color borderFor(boolean focused) {
        return focused && focusBorderColor != null ? focusBorderColor : border.getColor();
    }

    private static Insets copy(Insets insets) {
        return new Insets(insets.top, insets.left, insets.bottom, insets.right);
    }

    /** Builder for a shared component style. */
    public static final class Builder {
        private Insets padding = new Insets(6, 10, 6, 10);
        private BorderConfig border = new BorderConfig(6, new Color(205, 210, 215), 1);
        private Color background = Color.WHITE;
        private Color foreground = new Color(43, 47, 50);
        private Color placeholderForeground = new Color(133, 141, 148);
        private Color hoverBackground;
        private Color hoverForeground;
        private Color pressedBackground;
        private Color disabledBackground = new Color(239, 241, 243);
        private Color disabledForeground = new Color(145, 150, 155);
        private Color focusBorderColor = new Color(0, 120, 215);

        public Builder padding(PaddingConfig padding) {
            Objects.requireNonNull(padding, "padding");
            return padding(new Insets(padding.getPaddingUp(), padding.getPaddingLeft(),
                    padding.getPaddingBottom(), padding.getPaddingRight()));
        }

        public Builder padding(Insets padding) {
            Objects.requireNonNull(padding, "padding");
            if (padding.top < 0 || padding.left < 0 || padding.bottom < 0 || padding.right < 0) {
                throw new IllegalArgumentException("Padding must be zero or positive");
            }
            this.padding = copy(padding);
            return this;
        }

        /** Sets padding using CSS order: top, right, bottom, left. */
        public Builder padding(int top, int right, int bottom, int left) {
            return padding(new Insets(top, left, bottom, right));
        }

        public Builder padding(int vertical, int horizontal) {
            return padding(new Insets(vertical, horizontal, vertical, horizontal));
        }

        public Builder borderRadius(int radius) {
            this.border = new BorderConfig(radius, border.getColor(), border.getWidth());
            return this;
        }

        public Builder border(Color color, int width) {
            this.border = new BorderConfig(border.getRadius(), color, width);
            return this;
        }

        public Builder border(BorderConfig border) {
            this.border = Objects.requireNonNull(border, "border");
            return this;
        }

        public Builder background(Color color) {
            this.background = Objects.requireNonNull(color, "background");
            return this;
        }

        public Builder foreground(Color color) {
            this.foreground = Objects.requireNonNull(color, "foreground");
            return this;
        }

        public Builder placeholderForeground(Color color) {
            this.placeholderForeground = Objects.requireNonNull(color, "placeholder foreground");
            return this;
        }

        public Builder hover(Color background, Color foreground) {
            this.hoverBackground = background;
            this.hoverForeground = foreground;
            return this;
        }

        public Builder pressedBackground(Color color) {
            this.pressedBackground = color;
            return this;
        }

        public Builder disabled(Color background, Color foreground) {
            this.disabledBackground = background;
            this.disabledForeground = foreground;
            return this;
        }

        public Builder focusBorderColor(Color color) {
            this.focusBorderColor = color;
            return this;
        }

        public ComponentStyle build() { return new ComponentStyle(this); }
    }
}
