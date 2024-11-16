package org.flexswing.flexbox.components;

import org.flexswing.utils.StringValues;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class BordererButton extends JButton {
    private int borderRadius;
    private Color borderColor;
    private int borderWidth;
    private Color hoverColor; // Color para el estado hover
    private Color normalColor;// Color para el estado normal
    private Color hoverTextColor;
    private Color normalTextColor;

    public BordererButton(String text) {
        super(text);
        this.borderRadius = 0;
        this.borderColor = Color.BLACK;
        this.borderWidth = 0;
        Dimension size = new StringValues().getButtonSizeByItsText(this);
        this.setBounds(this.getX(), this.getY(), size.width, size.height);
    }

    public BordererButton(String text, int borderRadius, Color borderColor, int borderWidth) {
        super(text);
        this.borderRadius = borderRadius;
        this.borderColor = borderColor;
        this.borderWidth = borderWidth;
        this.removeFillAndFocusPainted();
        Dimension size = new StringValues().getButtonSizeByItsText(this);
        this.setBounds(this.getX(), this.getY(), size.width, size.height);
    }

    public BordererButton(String text, int borderRadius, Color borderColor, int borderWidth,Color buttomColor, Color hoverColor,Color colorText,Color colorTextHover){
        super(text);
        this.borderRadius = borderRadius;
        this.borderColor = borderColor;
        this.borderWidth = borderWidth;
        this.setHover(buttomColor,hoverColor,colorText,colorTextHover);
        Dimension size = new StringValues().getButtonSizeByItsText(this);
        this.setBounds(this.getX(), this.getY(), size.width, size.height);
    }

    private void initialize() {
        // Añadir listener para el efecto hover
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverColor);
                setForeground(hoverTextColor);
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(normalColor);
                setForeground(normalTextColor);
                repaint();
            }
//            TODO: AUN FALTA INTEGRAR CUANDO SE LE DA CLIC
//            @Override
//            public void mouseClicked(MouseEvent e) {
//                setBackground(getLighterColor(normalColor, 1));
//
//            }

        });
    }



    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        // Activar antialiasing para bordes suaves
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Dibujar el fondo del botón
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, this.getWidth(), this.getHeight(), borderRadius, borderRadius);
        super.paintComponent(g2);
        g2.dispose();
    }



    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        // Activar antialiasing para bordes suaves
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Dibujar el borde del botón
        g2.setColor(borderColor);
        g2.setStroke(new java.awt.BasicStroke(borderWidth));
        g2.drawRoundRect(borderWidth / 2, borderWidth / 2, getWidth() - borderWidth, getHeight() - borderWidth, borderRadius, borderRadius);
        g2.dispose();
    }

    private Color getLighterColor(Color color, int tonesLighter) {
        int r = Math.min(255, color.getRed() + tonesLighter * 20);
        int g = Math.min(255, color.getGreen() + tonesLighter * 20);
        int b = Math.min(255, color.getBlue() + tonesLighter * 20);
        return new Color(r, g, b);
    }

    public void setHover(Color buttonColor, Color buttonColorHover,Color textColor, Color textHoverColor){
        this.normalColor = buttonColor;
        this.hoverColor = buttonColorHover;

        this.setBackground(buttonColor);

        this.normalTextColor = textColor;
        this.hoverTextColor = textHoverColor;
        this.setForeground(textColor);
        this.removeFillAndFocusPainted();
        this.repaint();
        this.initialize();

    }

    public void setCustomBorder(int borderRadius, Color borderColor, int borderWidth) {

        this.borderRadius = borderRadius;
        this.borderColor = borderColor;
        this.borderWidth = borderWidth;
        this.removeFillAndFocusPainted();
    }
    public void setBorderRadius(int borderRadius) {
        this.borderRadius = borderRadius;
        this.removeFillAndFocusPainted();
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        this.removeFillAndFocusPainted();
    }

    public void setBorderWidth(int borderWidth) {
        this.borderWidth = borderWidth;
        this.removeFillAndFocusPainted();
    }
    private void removeFillAndFocusPainted(){
        setContentAreaFilled(false); // No relleno predefinido
        setFocusPainted(false); // No borde de enfoque
    }
}
