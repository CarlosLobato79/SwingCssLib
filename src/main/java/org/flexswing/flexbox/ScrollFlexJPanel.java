package org.flexswing.flexbox;

import org.flexswing.components.FlexComponent;
import org.flexswing.components.FlexConfig;
import org.flexswing.flexbox.components.BordererPanel;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;

public class ScrollFlexJPanel extends BordererPanel {
    public JScrollPane scrollPane;
    public FlexComponent flexComponent;

    public ScrollFlexJPanel(){
        super(1,Color.BLACK,2);
    }

    public ScrollFlexJPanel(int borderRadius, Color borderColor, int borderWidth) {
        super(borderRadius, borderColor, borderWidth);
    }


    public JScrollPane getScrollPane(){
        this.setPreferredSize(new Dimension(this.getWidth(),this.getHeight() - 10));
        this.scrollPane = new JScrollPane(this);
        customizeScrollPane(this.scrollPane);
        this.scrollPane.setBounds(this.getX(),this.getY(),this.getWidth()-5,this.getHeight()-5);
//        this.scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        return this.scrollPane;
    }


    public void setConfig(FlexConfig flexConfig,JFrame parentJFrame)  {
        this.flexComponent = new FlexComponent(this,flexConfig,parentJFrame);
        this.flexComponent.applyFlexboxSettings();
    }

    private  void customizeScrollPane(JScrollPane scrollPane) {
        // Personalizar la barra de desplazamiento vertical
        JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
        verticalScrollBar.setUI(new ModernScrollBarUI());

        // Personalizar la barra de desplazamiento horizontal (opcional)
        JScrollBar horizontalScrollBar = scrollPane.getHorizontalScrollBar();
        horizontalScrollBar.setUI(new ModernScrollBarUI());
    }
    // Clase que define una apariencia moderna para la barra de desplazamiento
    private  class ModernScrollBarUI extends BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            // Configurar los colores de la barra de desplazamiento
            thumbColor = new Color(100, 100, 100); // Color del "thumb" (la parte que se arrastra)
            thumbDarkShadowColor = new Color(80, 80, 80); // Color de la sombra oscura
            thumbLightShadowColor = new Color(120, 120, 120); // Color de la sombra clara
            trackColor = new Color(230, 230, 230); // Color del área en la que se mueve el "thumb"
            trackHighlightColor = new Color(200, 200, 200); // Color del área resaltada
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return new JButton() {
                @Override
                public Dimension getPreferredSize() {
                    return new Dimension(0, 0); // Botones sin tamaño visible
                }
            };
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return new JButton() {
                @Override
                public Dimension getPreferredSize() {
                    return new Dimension(0, 0); // Botones sin tamaño visible
                }
            };
        }
    }


}
