package org.swingcss.ui.controls;

import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.core.painting.RoundedComponentPainter;
import org.swingcss.style.ComponentStyle;

import javax.swing.JToggleButton;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import java.util.Objects;

/** Toggle button with independent selected colors and SwingCSS hover states. */
public class CssToggleButton extends JToggleButton {
    private ComponentStyle componentStyle;
    private Color selectedBackground;
    private Color selectedForeground = Color.WHITE;

    public CssToggleButton(String text) { this(text, ComponentStyle.builder().build()); }
    public CssToggleButton(String text, ComponentStyle style) {
        super(text);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setRolloverEnabled(true);
        setStyle(style);
    }

    public final void setStyle(ComponentStyle style) {
        componentStyle = Objects.requireNonNull(style, "style");
        Insets p = style.getPadding();
        setBorder(new EmptyBorder(p.top, p.left, p.bottom, p.right));
        selectedBackground = style.getPressedBackground() != null
                ? style.getPressedBackground() : style.getFocusBorderColor();
        super.setBackground(style.getBackground());
        super.setForeground(style.getForeground());
        repaint();
        revalidate();
    }

    public ComponentStyle getStyle() { return componentStyle; }
    public void setPadding(PaddingConfig padding) { setStyle(componentStyle.toBuilder().padding(padding).build()); }
    public void setBorderRadius(int radius) { setStyle(componentStyle.toBuilder().borderRadius(radius).build()); }

    /** Sets the colors displayed while the toggle is selected. */
    public void setSelectedColors(Color background, Color foreground) {
        selectedBackground = Objects.requireNonNull(background, "background");
        selectedForeground = Objects.requireNonNull(foreground, "foreground");
        repaint();
    }

    @Override public Color getForeground() {
        if (componentStyle == null) return super.getForeground();
        if (isSelected()) return selectedForeground;
        return componentStyle.foregroundFor(isEnabled(), getModel().isRollover());
    }

    @Override protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color background = isSelected() && selectedBackground != null ? selectedBackground
                : componentStyle.backgroundFor(isEnabled(), getModel().isRollover(), getModel().isPressed());
        if (background != null) {
            float inset = componentStyle.getBorderWidth() / 2f;
            g.setColor(background);
            g.fill(new RoundRectangle2D.Float(inset, inset,
                    Math.max(0, getWidth() - componentStyle.getBorderWidth()),
                    Math.max(0, getHeight() - componentStyle.getBorderWidth()),
                    componentStyle.getBorderRadius() * 2f, componentStyle.getBorderRadius() * 2f));
        }
        g.dispose();
        super.paintComponent(graphics);
    }

    @Override protected void paintBorder(Graphics graphics) {
        RoundedComponentPainter.paintBorder(graphics, this, componentStyle, isFocusOwner());
    }
}
