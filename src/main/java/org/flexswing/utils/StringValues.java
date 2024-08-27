package org.flexswing.utils;

import javax.swing.*;
import java.awt.*;

public class StringValues {

    public  Dimension getLabelSizeByItText(JLabel label) {
        FontMetrics metrics = label.getFontMetrics(label.getFont());
        int width = metrics.stringWidth(label.getText());
        int height = metrics.getHeight();
        // Añadir un pequeño margen para que no quede justo
        return new Dimension(width,height);
    }
}
