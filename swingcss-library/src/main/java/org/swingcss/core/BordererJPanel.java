package org.swingcss.core;

import javax.swing.*;
import java.awt.*;

/**
 * Swing panel base class that paints an optional background and rounded border.
 *
 * <p>The radius and border width are measured in pixels. The panel is non-opaque
 * so its rounded corners can show the parent component behind it.</p>
 *
 * @see org.swingcss.ui.containers.FlexJPanel
 */
public abstract class BordererJPanel extends JPanel {

    private final int borderRadius;
    private final Color borderColor;
    private final int borderWidth;

    /** Creates a panel without a custom border. */
    public BordererJPanel() {
        this.borderRadius = 0;
        this.borderColor = null;
        this.borderWidth = 0;
        this.setOpaque(false);
    }

    /**
     * Creates a panel with rounded corners and an optional outline.
     *
     * @param borderRadius corner arc diameter in pixels
     * @param borderColor outline color, or {@code null} to omit the outline
     * @param borderWidth outline thickness in pixels
     */
    public BordererJPanel(int borderRadius, Color borderColor, int borderWidth) {
        this.borderRadius = borderRadius;
        this.borderColor = borderColor;
        this.borderWidth = borderWidth;
        this.setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Ajustar el área de dibujo para el fondo del panel
        if (getBackground() != null) {
            g2.setColor(getBackground());
            g2.fillRoundRect(borderWidth / 2, borderWidth / 2,
                    Math.max(0, getWidth() - borderWidth), Math.max(0, getHeight() - borderWidth),
                    borderRadius, borderRadius);
        }

        g2.dispose();


    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (borderColor != null && borderWidth > 0) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(borderWidth));
            g2.drawRoundRect(borderWidth / 2, borderWidth / 2,
                    Math.max(0, getWidth() - borderWidth), Math.max(0, getHeight() - borderWidth),
                    borderRadius, borderRadius);
        }

        g2.dispose();
    }


}
