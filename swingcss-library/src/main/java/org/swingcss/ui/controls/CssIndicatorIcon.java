package org.swingcss.ui.controls;

import org.swingcss.style.ComponentStyle;

import javax.swing.AbstractButton;
import javax.swing.Icon;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;

/** Shared vector icon for SwingCSS checkbox and radio controls. */
final class CssIndicatorIcon implements Icon {
    private static final int SIZE = 18;
    private final ComponentStyle style;
    private final boolean radio;

    CssIndicatorIcon(ComponentStyle style, boolean radio) {
        this.style = style;
        this.radio = radio;
    }

    @Override public int getIconWidth() { return SIZE; }
    @Override public int getIconHeight() { return SIZE; }

    @Override
    public void paintIcon(Component component, Graphics graphics, int x, int y) {
        if (!(component instanceof AbstractButton)) return;
        AbstractButton button = (AbstractButton) component;
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        boolean selected = button.isSelected();
        Color fill = !button.isEnabled() && style.getDisabledBackground() != null
                ? style.getDisabledBackground()
                : selected
                    ? (style.getFocusBorderColor() == null ? style.getBorderColor() : style.getFocusBorderColor())
                    : style.getBackground();
        Color outline = button.isFocusOwner() ? style.borderFor(true) : style.getBorderColor();
        if (fill != null) g.setColor(fill);
        if (radio) {
            g.fill(new Ellipse2D.Float(x + 1, y + 1, SIZE - 2, SIZE - 2));
            g.setColor(outline == null ? fill : outline);
            g.setStroke(new BasicStroke(1.25f));
            g.draw(new Ellipse2D.Float(x + 1, y + 1, SIZE - 2, SIZE - 2));
            if (selected) {
                g.setColor(button.isEnabled() ? Color.WHITE : style.getDisabledForeground());
                g.fill(new Ellipse2D.Float(x + 6, y + 6, SIZE - 12, SIZE - 12));
            }
        } else {
            g.fill(new RoundRectangle2D.Float(x + 1, y + 1, SIZE - 2, SIZE - 2, 5, 5));
            g.setColor(outline == null ? fill : outline);
            g.setStroke(new BasicStroke(1.25f));
            g.draw(new RoundRectangle2D.Float(x + 1, y + 1, SIZE - 2, SIZE - 2, 5, 5));
            if (selected) {
                g.setColor(button.isEnabled() ? Color.WHITE : style.getDisabledForeground());
                g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.drawLine(x + 5, y + 9, x + 8, y + 12);
                g.drawLine(x + 8, y + 12, x + 13, y + 6);
            }
        }
        g.dispose();
    }
}
