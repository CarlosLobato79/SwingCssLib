package org.swingcss.ui.controls;

import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.core.painting.RoundedComponentPainter;
import org.swingcss.style.ComponentStyle;

import javax.swing.JButton;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Insets;
import java.util.Objects;

/** JButton with configurable SwingCSS padding, rounded corners, and interaction states. */
public class CssButton extends JButton {
    private ComponentStyle componentStyle;

    public CssButton(String text) {
        this(text, ComponentStyle.builder().build());
    }

    public CssButton(String text, ComponentStyle style) {
        super(text);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setRolloverEnabled(true);
        setStyle(style);
    }

    public final void setStyle(ComponentStyle style) {
        this.componentStyle = Objects.requireNonNull(style, "style");
        Insets padding = style.getPadding();
        setBorder(new EmptyBorder(padding.top, padding.left, padding.bottom, padding.right));
        super.setBackground(style.getBackground());
        super.setForeground(style.getForeground());
        repaint();
        revalidate();
    }

    public ComponentStyle getStyle() { return componentStyle; }

    public void setPadding(PaddingConfig padding) {
        setStyle(componentStyle.toBuilder().padding(padding).build());
    }

    public void setBorderRadius(int radius) {
        setStyle(componentStyle.toBuilder().borderRadius(radius).build());
    }

    @Override
    public Color getForeground() {
        if (componentStyle == null) return super.getForeground();
        return componentStyle.foregroundFor(isEnabled(), getModel().isRollover());
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        RoundedComponentPainter.paintBackground(graphics, this, componentStyle,
                getModel().isRollover(), getModel().isPressed());
        super.paintComponent(graphics);
    }

    @Override
    protected void paintBorder(Graphics graphics) {
        RoundedComponentPainter.paintBorder(graphics, this, componentStyle, isFocusOwner());
    }
}
