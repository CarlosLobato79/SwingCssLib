package org.swingcss.core.painting;

import org.swingcss.style.ComponentStyle;

import javax.swing.text.JTextComponent;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;

/** Paints hint text without inserting it into a text component's document. */
public final class PlaceholderPainter {
    private PlaceholderPainter() { }

    public static void paint(Graphics graphics, JTextComponent component, String placeholder,
                             ComponentStyle style, boolean singleLine) {
        if (placeholder == null || placeholder.isEmpty() || !component.getText().isEmpty()) return;

        Graphics2D g = (Graphics2D) graphics.create();
        Insets insets = component.getInsets();
        g.clipRect(insets.left, insets.top,
                Math.max(0, component.getWidth() - insets.left - insets.right),
                Math.max(0, component.getHeight() - insets.top - insets.bottom));
        g.setFont(component.getFont());
        g.setColor(component.isEnabled()
                ? style.getPlaceholderForeground()
                : style.getDisabledForeground());

        FontMetrics metrics = g.getFontMetrics();
        int x = insets.left;
        int y = singleLine
                ? (component.getHeight() - metrics.getHeight()) / 2 + metrics.getAscent()
                : insets.top + metrics.getAscent();
        String[] lines = placeholder.split("\\n", -1);
        for (String line : lines) {
            g.drawString(line, x, y);
            y += metrics.getHeight();
        }
        g.dispose();
    }
}
