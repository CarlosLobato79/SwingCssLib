package org.flexswing.flexbox.components;

import javax.swing.*;
import java.awt.*;

public abstract class BordererPanel extends JPanel {

    private final int borderRadius;
    private final Color borderColor;
    private final int borderWidth;

    public BordererPanel() {
        this.borderRadius = 0;
        this.borderColor = null;
        this.borderWidth = 0;
        this.setOpaque(false);
    }

    public BordererPanel(int borderRadius, Color borderColor, int borderWidth) {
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
        g2.setColor(getBackground());
        g2.fillRoundRect(borderWidth / 2, borderWidth / 2,
                getWidth() - borderWidth, getHeight() - borderWidth,
                borderRadius, borderRadius);

        g2.dispose();


    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(borderWidth));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1,
                borderRadius, borderRadius);

        g2.dispose();
    }


}
