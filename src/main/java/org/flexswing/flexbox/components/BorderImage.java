package org.flexswing.flexbox.components;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class BorderImage extends JLabel {
    private int borderRadius; // Porcentaje del radio del borde (0 a 100)
    private Color borderColor; // Color del borde
    private int borderWidth; // Grosor del borde
    private Icon icon;


    public BorderImage(Icon icon){
        this.icon = icon;
        this.borderRadius = 0;
        this.borderColor = null;
        this.borderWidth = 0;
        setOpaque(false);  // Para
    }
    public BorderImage(Icon icon, int borderRadius, Color borderColor, int borderWidth) {
        this.icon = icon;
        this.borderRadius = borderRadius;
        this.borderColor = borderColor;
        this.borderWidth = borderWidth;
        setOpaque(false);  // Para asegurar que solo se dibuje el contenido personalizado
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Obtener el tamaño del componente
        int width = getWidth();
        int height = getHeight();

        // Calcular el radio del borde en píxeles
        int actualBorderRadius = Math.min(width, height) * borderRadius / 100;

        // Crear un área con bordes redondeados
        Shape borderShape = new RoundRectangle2D.Double(0, 0, width, height, actualBorderRadius, actualBorderRadius);

        // Configurar el clip para recortar la imagen al área redondeada
        g2.setClip(borderShape);

        // Dibujar el icono dentro del área redondeada
        if (icon != null) {
            icon.paintIcon(this, g2, 0, 0);
        }

        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Obtener el tamaño del componente
        int width = getWidth();
        int height = getHeight();

        // Calcular el radio del borde en píxeles
        int actualBorderRadius = Math.min(width, height) * borderRadius / 100;

        // Dibujar el borde redondeado
        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(borderWidth)); // Ajustar el grosor del borde
        g2.draw(new RoundRectangle2D.Double(borderWidth / 2.0, borderWidth / 2.0, width - borderWidth, height - borderWidth, actualBorderRadius, actualBorderRadius));

        g2.dispose();
    }

    public void setBorderRadius(int borderRadius) {
        this.borderRadius = borderRadius;
        repaint(); // Volver a pintar el componente cuando se cambie el radio
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint(); // Volver a pintar el componente cuando se cambie el color del borde
    }

    public void setBorderWidth(int borderWidth) {
        this.borderWidth = borderWidth;
        repaint(); // Volver a pintar el componente cuando se cambie el grosor del borde
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
        repaint(); // Volver a pintar el componente cuando se cambie el icono
    }
}
