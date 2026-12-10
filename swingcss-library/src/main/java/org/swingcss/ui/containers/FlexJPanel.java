package org.swingcss.ui.containers;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.core.BordererJPanel;
import org.swingcss.flexbox.ParentContainerGenerator;
import org.swingcss.interfaces.SetConfigFlex;
import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.config.margin.MarginConfig;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.border.EmptyBorder;

/**
 * Swing panel that applies Flexbox-inspired layout rules to its children.
 *
 * <p>The panel can also draw a rounded border and reserve internal padding.
 * Use {@link #add(Component, MarginConfig)} to add a child with external
 * margin; the margin wrapper participates in the Flexbox layout.</p>
 *
 * <p>Call {@link #setConfig(JFrame)} after adding children and placing this
 * panel in its parent so its dimensions are available to the layout engine.</p>
 */
public class FlexJPanel extends BordererJPanel implements SetConfigFlex {
    private static final int GRID_SPACING = 10; // Espaciado de la cuadrícula
    private final FlexConfig flexConfig;
    private final PaddingConfig paddingConfig;
    private JFrame parentJFrame;
    private ParentContainerGenerator flexComponent;
    private JPanel jPanel;
    private int borderRadius;
    private int borderWidth;

    /** Creates a flex panel with no extra padding or rounded border. */
    public FlexJPanel(FlexConfig flexConfig, JFrame parentJframe) {
        super(0, new Color(0, 0, 0, 0), 0);
        this.flexConfig = flexConfig;
        this.parentJFrame = parentJframe;
        this.paddingConfig = new PaddingConfig(0, 0);

    }

    /** Creates a flex panel with explicit internal padding. */
    public FlexJPanel(FlexConfig flexConfig, JFrame parentJframe, PaddingConfig paddingConfig) {
        super(0, new Color(0, 0, 0, 0), 0);
        this.flexConfig = flexConfig;
        this.parentJFrame = parentJframe;
        this.paddingConfig = paddingConfig;
    }

    /**
     * Creates a flex panel with a rounded border and default padding equal to
     * the border width on both axes.
     *
     * @param borderRadius corner radius in pixels
     * @param borderColor border color
     * @param borderWidth border thickness in pixels
     * @param flexConfig Flexbox properties for this container
     * @param parentJframe owning frame used by the layout integration
     */
    public FlexJPanel(int borderRadius, Color borderColor, int borderWidth, FlexConfig flexConfig, JFrame parentJframe) {
        super(borderRadius, borderColor, borderWidth);
        this.flexConfig = flexConfig;
        this.parentJFrame = parentJframe;
        this.borderWidth = borderWidth;
        this.borderRadius = borderRadius;
        this.paddingConfig = new PaddingConfig(borderWidth, borderWidth);
    }

    /** Creates a flex panel with rounded border and explicit padding. */
    public FlexJPanel(int borderRadius, Color borderColor, int borderWidth, FlexConfig flexConfig, JFrame parentJframe, PaddingConfig paddingConfig) {
        super(borderRadius, borderColor, borderWidth);
        this.flexConfig = flexConfig;
        this.parentJFrame = parentJframe;
        this.borderWidth = borderWidth;
        this.borderRadius = borderRadius;
        this.paddingConfig = paddingConfig;
    }

    /**
     * Adds a child while reserving its external margin in the flex layout.
     * The returned component is the wrapper managed by Flexbox; the supplied
     * component is placed inside it.
     *
     * @param component child component to add
     * @param margin external spacing in pixels
     * @return wrapper component used by this panel's layout
     * @throws IllegalArgumentException if the component or margin is null
     */
    public Component add(Component component, MarginConfig margin) {
        if (component == null || margin == null) {
            throw new IllegalArgumentException("Component and margin must not be null");
        }
        JPanel marginWrapper = new JPanel(new BorderLayout());
        marginWrapper.setOpaque(false);
        marginWrapper.setBorder(new EmptyBorder(margin.getTop(), margin.getLeft(), margin.getBottom(), margin.getRight()));
        marginWrapper.add(component, BorderLayout.CENTER);

        Dimension childSize = component.getPreferredSize();
        if (childSize == null || childSize.width <= 0 || childSize.height <= 0) {
            childSize = component.getSize();
        }
        Dimension outerSize = new Dimension(
                childSize.width + margin.getLeft() + margin.getRight(),
                childSize.height + margin.getTop() + margin.getBottom());
        marginWrapper.setPreferredSize(outerSize);
        marginWrapper.setBounds(component.getX(), component.getY(), outerSize.width, outerSize.height);
        super.add(marginWrapper);
        return marginWrapper;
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


    /** Initializes Flexbox layout after the panel has a size and its children have been added. */
    @Override
    public void setConfig(JFrame parentJframe) {

        this.parentJFrame = parentJframe;

//      Se realiza la creacion de un nuevo panel adentro del panel principal para poder obtener simularlo el padding
        this.jPanel = new FlexJPanel(this.borderRadius, getBackground(), this.borderWidth, new FlexConfig.Builder().build(), null);
        jPanel.setBounds(
                paddingConfig.getPaddingLeft(),
                paddingConfig.getPaddingUp(),
                Math.max(0, getWidth() - paddingConfig.getPaddingLeft() - paddingConfig.getPaddingRight()),
                Math.max(0, getHeight() - paddingConfig.getPaddingUp() - paddingConfig.getPaddingBottom())
        );
//        le asignamos el mismo background para que no se distinga
        this.jPanel.setBackground(this.getBackground());
        //le pasamos los hijos del panel principal al panel hijo
        for (Component component : this.getComponents()) {
            this.jPanel.add(component);
        }
//        Desactivamos el layout por defecto
        this.setLayout(null);
//        Eliminamos los componentes del padre
        this.removeAll();
//        Agregamos el nuevo panel al panel padre
        this.add(this.jPanel);
//        para que acepte la configuracion del flexbox necesitamos realizar un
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
                            Math.max(0, getWidth() - paddingConfig.getPaddingLeft() - paddingConfig.getPaddingRight()),
                            Math.max(0, getHeight() - paddingConfig.getPaddingUp() - paddingConfig.getPaddingBottom())
                    );
                }
            });
        }

    }


}
