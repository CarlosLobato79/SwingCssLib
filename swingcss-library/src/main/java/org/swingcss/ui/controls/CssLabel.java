package org.swingcss.ui.controls;

import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.core.painting.RoundedComponentPainter;
import org.swingcss.style.ComponentStyle;

import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Insets;
import java.util.Objects;

/** JLabel with SwingCSS padding, background, foreground, and rounded border. */
public class CssLabel extends JLabel {
    private ComponentStyle componentStyle;

    public CssLabel() { this("", ComponentStyle.builder().build()); }
    public CssLabel(String text) { this(text, ComponentStyle.builder().build()); }
    public CssLabel(String text, ComponentStyle style) {
        super(text);
        setOpaque(false);
        setStyle(style);
    }

    public final void setStyle(ComponentStyle style) {
        componentStyle = Objects.requireNonNull(style, "style");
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
        return componentStyle.foregroundFor(isEnabled(), false);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        RoundedComponentPainter.paintBackground(graphics, this, componentStyle, false, false);
        super.paintComponent(graphics);
    }

    @Override
    protected void paintBorder(Graphics graphics) {
        RoundedComponentPainter.paintBorder(graphics, this, componentStyle, isFocusOwner());
    }
}
