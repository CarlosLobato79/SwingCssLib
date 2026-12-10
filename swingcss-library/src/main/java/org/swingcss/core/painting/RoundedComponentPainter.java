package org.swingcss.core.painting;

import org.swingcss.style.ComponentStyle;

import javax.swing.JComponent;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;

/** Shared Java2D painting for rounded SwingCSS controls. */
public final class RoundedComponentPainter {
    private RoundedComponentPainter() { }

    public static void paintBackground(Graphics graphics, JComponent component, ComponentStyle style,
                                       boolean hovered, boolean pressed) {
        Color background = style.backgroundFor(component.isEnabled(), hovered, pressed);
        if (background == null) return;
        Graphics2D g = (Graphics2D) graphics.create();
        configure(g);
        float inset = style.getBorderWidth() / 2.0f;
        float width = Math.max(0, component.getWidth() - style.getBorderWidth());
        float height = Math.max(0, component.getHeight() - style.getBorderWidth());
        g.setColor(background);
        g.fill(new RoundRectangle2D.Float(inset, inset, width, height,
                style.getBorderRadius() * 2.0f, style.getBorderRadius() * 2.0f));
        g.dispose();
    }

    public static void paintBorder(Graphics graphics, JComponent component, ComponentStyle style,
                                   boolean focused) {
        int width = style.getBorderWidth();
        Color color = style.borderFor(focused);
        if (width <= 0 || color == null) return;
        Graphics2D g = (Graphics2D) graphics.create();
        configure(g);
        g.setColor(color);
        g.setStroke(new BasicStroke(width));
        float inset = width / 2.0f;
        float shapeWidth = Math.max(0, component.getWidth() - width);
        float shapeHeight = Math.max(0, component.getHeight() - width);
        g.draw(new RoundRectangle2D.Float(inset, inset, shapeWidth, shapeHeight,
                style.getBorderRadius() * 2.0f, style.getBorderRadius() * 2.0f));
        g.dispose();
    }

    private static void configure(Graphics2D graphics) {
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
    }
}
