package org.flexswing.utils;

import javax.swing.*;
import java.awt.*;

public class StringValues {

    public  Dimension getLabelSizeByItText(JLabel label) {
        FontMetrics metrics = label.getFontMetrics(label.getFont());
        int width = metrics.stringWidth(label.getText());
        int height = metrics.getHeight();
        return new Dimension(width,height);
    }

    public Dimension getButtonSizeByItsText(JButton button) {
        // Obtener las métricas de la fuente
        FontMetrics metrics = button.getFontMetrics(button.getFont());

        // Obtener el ancho y alto del texto
        int textWidth = metrics.stringWidth(button.getText());
        int textHeight = metrics.getHeight();

        // Añadir el padding del botón (espacio entre el texto y los bordes del botón)
        Insets insets = button.getInsets();
        int totalWidth = textWidth + insets.left + insets.right;
        int totalHeight = textHeight + insets.top + insets.bottom;

        // Añadir espacio adicional si es necesario, por ejemplo, un margen extra
        int extraWidth = 10; // Ajusta según sea necesario
        int extraHeight = 10; // Ajusta según sea necesario

        return new Dimension(totalWidth + extraWidth, totalHeight + extraHeight);
    }

}
