package org.flexswing.flexbox.components;

import org.flexswing.utils.StringValues;

import javax.swing.*;
import java.awt.*;

public class BordererLabel extends JLabel {
    private int borderRadius;
    private Color borderColor = null;
    private int borderWidth;
    private Boolean borderActive = false;

    public BordererLabel(String text) {
        super(text);
        this.setOpaque(false);
        JLabel label = new JLabel(text);
        Dimension size = new StringValues().getLabelSizeByItText(label);

    }

    public BordererLabel(String text, Font font) {
        super(text);
        this.setFont(font);
        this.setOpaque(false);
        Dimension size = new StringValues().getLabelSizeByItText(this);
//        this.setBounds(0, 0, size.width, size.height+2);
    }

    public BordererLabel(String text, Font font, int borderRadius, Color borderColor, int borderWidth) {
        super(text);
        this.borderRadius = borderRadius;
        this.borderColor = borderColor;
        this.borderWidth = borderWidth;
        this.setFont(font);
        this.setOpaque(false);
        borderActive = true;
    }


    @Override
    public void setFont(Font font) {
        super.setFont(font);
        Dimension size = new StringValues().getLabelSizeByItText(this);
        this.setBounds(this.getWidth(), this.getHeight(), size.width, size.height);
    }

    @Override
    protected void paintBorder(Graphics g) {
        if (borderActive) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(borderWidth));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1,
                    borderRadius, borderRadius);
            g2.dispose();
        }
    }
}
