package org.swingcss.ui.controls;

import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.core.painting.PlaceholderPainter;
import org.swingcss.core.painting.RoundedComponentPainter;
import org.swingcss.style.ComponentStyle;

import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.Color;
import java.util.Objects;

/** JPasswordField with configurable SwingCSS padding and rounded background/border. */
public class CssPasswordField extends JPasswordField {
    private ComponentStyle componentStyle;
    private String placeholder = "";

    public CssPasswordField() { this("", 0, ComponentStyle.builder().build()); }
    public CssPasswordField(int columns) { this("", columns, ComponentStyle.builder().build()); }
    public CssPasswordField(String text) { this(text, 0, ComponentStyle.builder().build()); }
    public CssPasswordField(String text, int columns) { this(text, columns, ComponentStyle.builder().build()); }

    public CssPasswordField(String text, ComponentStyle style) { this(text, 0, style); }

    public CssPasswordField(String text, int columns, ComponentStyle style) {
        super(text, columns);
        setOpaque(false);
        setStyle(style);
    }

    public final void setStyle(ComponentStyle style) {
        this.componentStyle = Objects.requireNonNull(style, "style");
        Insets padding = style.getPadding();
        setBorder(new EmptyBorder(padding.top, padding.left, padding.bottom, padding.right));
        setBackground(style.getBackground());
        setForeground(style.getForeground());
        repaint();
        revalidate();
    }

    public ComponentStyle getStyle() { return componentStyle; }

    /** Sets hint text that appears only while the password document is empty. */
    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder == null ? "" : placeholder;
        repaint();
    }

    public String getPlaceholder() { return placeholder; }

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
        PlaceholderPainter.paint(graphics, this, placeholder, componentStyle, true);
    }

    @Override
    protected void paintBorder(Graphics graphics) {
        RoundedComponentPainter.paintBorder(graphics, this, componentStyle, isFocusOwner());
    }
}
