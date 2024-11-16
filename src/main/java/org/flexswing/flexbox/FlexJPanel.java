package org.flexswing.flexbox;

import org.flexswing.components.FlexConfig;
import org.flexswing.flexbox.components.BordererPanel;
import org.flexswing.interfaces.SetConfigFlex;
import org.flexswing.layout.boxconfig.PaddingConfig;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

/**
 * Este es un panel que ya trae integrado el flex
 */
public class FlexJPanel extends BordererPanel implements SetConfigFlex {
    private static final int GRID_SPACING = 10; // Espaciado de la cuadrícula
    private final FlexConfig flexConfig;
    private final PaddingConfig paddingConfig;
    private JFrame parentJFrame;
    private ParentContainerGenerator flexComponent;
    private JPanel jPanel;
    private int borderRadius;
    private int borderWidth;

    public FlexJPanel(FlexConfig flexConfig, JFrame parentJframe) {
        super(0, new Color(0, 0, 0, 0), 0);
        this.flexConfig = flexConfig;
        this.parentJFrame = parentJframe;
        this.paddingConfig = new PaddingConfig(0, 0);

    }

    public FlexJPanel(FlexConfig flexConfig, JFrame parentJframe, PaddingConfig paddingConfig) {
        super(0, new Color(0, 0, 0, 0), 0);
        this.flexConfig = flexConfig;
        this.parentJFrame = parentJframe;
        this.paddingConfig = paddingConfig;
    }

    public FlexJPanel(int borderRadius, Color borderColor, int borderWidth, FlexConfig flexConfig, JFrame parentJframe) {
        super(borderRadius, borderColor, borderWidth);
        this.flexConfig = flexConfig;
        this.parentJFrame = parentJframe;
        this.borderWidth = borderWidth;
        this.borderRadius = borderRadius;
        this.paddingConfig = new PaddingConfig(borderWidth, borderWidth);
    }

    public FlexJPanel(int borderRadius, Color borderColor, int borderWidth, FlexConfig flexConfig, JFrame parentJframe, PaddingConfig paddingConfig) {
        super(borderRadius, borderColor, borderWidth);
        this.flexConfig = flexConfig;
        this.parentJFrame = parentJframe;
        this.borderWidth = borderWidth;
        this.borderRadius = borderRadius;
        this.paddingConfig = paddingConfig;
    }


//    @Override
//    protected void paintComponent(Graphics g) {
//        super.paintComponent(g); // Llamar al método de la superclase
//
//        // Convertir Graphics a Graphics2D para mayor control
//        Graphics2D g2d = (Graphics2D) g;
//
//        // Configurar el color y el grosor de las líneas de la cuadrícula
//        g2d.setColor(Color.GRAY);
//        g2d.setStroke(new BasicStroke(1)); // Grosor de la línea
//
//        // Obtener las dimensiones del panel
//        int width = getWidth();
//        int height = getHeight();
//
//        // Dibujar líneas horizontales
//        for (int y = 0; y <= height; y += GRID_SPACING) {
//            g2d.drawLine(0, y, width, y);
//        }
//
//        // Dibujar líneas verticales
//        for (int x = 0; x <= width; x += GRID_SPACING) {
//            g2d.drawLine(x, 0, x, height);
//        }
//    }


    @Override
    public void setConfig(JFrame parentJframe) {
        this.parentJFrame = parentJframe;


        this.jPanel = new FlexJPanel(this.borderRadius, getBackground(), this.borderWidth, new FlexConfig.Builder().build(), null);
        jPanel.setBounds(
                paddingConfig.getPaddingLeft(),
                paddingConfig.getPaddingUp(),
                getWidth() - paddingConfig.getPaddingRight(),
                getHeight() - paddingConfig.getPaddingBottom()
        );

        this.jPanel.setBackground(this.getBackground());

        for (Component component : this.getComponents()) {
            Component compo = component;
            this.jPanel.add(compo);
        }
        this.setLayout(null);
        this.removeAll();
        this.add(this.jPanel);

        this.flexComponent = new ParentContainerGenerator(this.jPanel, this.flexConfig, parentJframe);
        this.flexComponent.applyFlexboxSettings();
        this.revalidate();
        this.repaint();


        if (this.getLayout() == null) {
            this.addComponentListener(new ComponentAdapter() {
                @Override
                public void componentResized(ComponentEvent e) {
                    jPanel.setBounds(
                            paddingConfig.getPaddingLeft(),
                            paddingConfig.getPaddingUp(),
                            getWidth() - (paddingConfig.getPaddingRight()),
                            getHeight() - (paddingConfig.getPaddingBottom())
                    );
                }
            });
        }

    }


}
