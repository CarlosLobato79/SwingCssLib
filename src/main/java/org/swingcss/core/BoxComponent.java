package org.swingcss.core;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.flexbox.*;
import org.swingcss.layout.flexbox.strategy.*;

import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

/**
 * Clase base abstracta para componentes en FlexSwing que se comportan según el modelo Flexbox.
 * Esta clase define propiedades y métodos comunes que deben ser implementados por
 * todos los componentes que siguen el modelo Flexbox. Puede ser extendida por contenedores
 * (`BoxContainer`), proporcionando una base para
 * implementar la lógica específica del modelo Flexbox.
 *
 * @see BoxContainer
 */
public abstract class BoxComponent {
    private final HashMap<Component, ComponentsData> componentsDataHashMap = new HashMap<>();
    private JFrame parentFrame;
    private JComponent container;
    private FlexConfig flexConfig;
    private boolean initialConfig = false; // Analiza los posibles candidatos para el recalculo
    private boolean settingsActive = false;

    public BoxComponent() {
        throw new RuntimeException("Don't instantiate this class with this constructor");
    }

    /**
     * Constructor que inicializa el componente con la configuración Flexbox.
     *
     * @param container
     *         El componente de Swing asociado.
     * @param flexConfig
     *         La configuración Flexbox para el componente.
     */
    public BoxComponent(JComponent container, FlexConfig flexConfig, JFrame parentJFrame) {

        this.container = container;
        this.flexConfig = flexConfig;
        this.parentFrame = parentJFrame;

        container.setLayout(null);

        for (Component component : this.container.getComponents()) {
            component.setBounds(component.getX(), 0, component.getWidth(), component.getHeight());
            ComponentsData componentsData = new ComponentsData();
            componentsData.positionX = component.getX();
            componentsData.positionY = component.getY();
            componentsData.sizeWidth = component.getWidth();
            componentsData.sizeHeight = component.getHeight();
            componentsDataHashMap.put(component, componentsData);
        }
        this.eventReload();
    }
    /**
     * Obtiene si la configuración está activa.
     *
     * @return Verdadero si la configuración está activa, falso en caso contrario.
     */
    private Boolean getSettingsActive() {
        return this.settingsActive;
    }

    /**
     * Establece un listener en el contenedor para manejar los eventos de cambio de tamaño.
     * Cuando se produce un cambio en el tamaño del contenedor, se restauran los ajustes predeterminados
     * y se aplican las nuevas configuraciones de Flexbox.
     */
//    private void eventReload() {
//        this.container.addComponentListener(new ComponentAdapter() {
//            @Override
//            public void componentResized(ComponentEvent e) {
//                if (getSettingsActive()) {
//                    System.out.println("Resized");
//                    restoreDefaultSettings();
//                    try {
//                        applyFlexboxSettings();
//                    } catch (Exception ex) {
//                        throw new RuntimeException(ex);
//                    }
//                }
//            }
//        });
//    }

//     ❶  Timer de un solo disparo; se reinicia cada vez que llega un nuevo evento
    private final Timer resizeDebounceTimer = new Timer(100, e -> {
        if (getSettingsActive()) {
            restoreDefaultSettings();
            applyFlexboxSettings();  // ya estamos en EDT
        }
    });

    {
        resizeDebounceTimer.setRepeats(false);      // ❷  Solo se dispara una vez
    }

    private void eventReload() {
        this.container.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                resizeDebounceTimer.restart();      // ❸  Reinicia el temporizador
            }
        });
    }


    /**
     * Restaura la configuración predeterminada de los componentes.
     */
    private void restoreDefaultSettings() {
        for (Component component : container.getComponents()) {
            ComponentsData componentsData = componentsDataHashMap.get(component);
            component.setBounds(componentsData.positionX, componentsData.positionY, componentsData.sizeWidth, componentsData.sizeHeight);
        }
//        this.updateComponents();
    }

    /**
     * Aplica la configuración Flexbox al componente.
     *
     * @throws Exception
     *         Si ocurre un error durante la aplicación de la configuración.
     */
    public void applyFlexboxSettings() {

        this.settingsActive = true;
        this.container.setIgnoreRepaint(true);

        // Aplicar dirección de flexión
        if (this.getFlexConfig().isFlexDirectionSet()) {
            Component[] componentsResult = new FlexDirectionImpl().apply(this.getContainer(), this.getFlexConfig().getFlexDirection(), this.getComponentsRoot(), this.getFlexConfig(), this.initialConfig);
            this.removeAllComponents();
            this.addNewComponents(componentsResult, true);
        }

        // Aplicar alineación de ítems
        if (this.getFlexConfig().isAlignItemsSet()) {
            Component[] componentsResult = new AlignItemsImpl().apply(this.getContainer(), this.getFlexConfig().getAlignItems(), this.getComponentsRoot(), this.getFlexConfig(), this.initialConfig);
            this.removeAllComponents();
            this.addNewComponents(componentsResult, true);
        }


        // Aplicar alineación del contenido
        if (this.getFlexConfig().getAlignContent() != null) {
            Component[] componentsResult = new AlignContentImpl().apply(this.getContainer(), this.getFlexConfig().getAlignContent(), this.getComponentsRoot(), this.getFlexConfig(), this.initialConfig);
            this.removeAllComponents();
            this.addNewComponents(componentsResult, false);
        }

        // Aplicar justificación del contenido
        if (this.getFlexConfig().getJustifyContent() != null) {
            Component[] componentsResult = new JustifyContentImpl().apply(this.getContainer(), this.getFlexConfig().getJustifyContent(), this.getComponentsRoot(), this.getFlexConfig(), this.initialConfig);
            this.removeAllComponents();
            this.addNewComponents(componentsResult, false);
        }

        // Aplicar envoltura (wrap)
        if (this.getFlexConfig().getWrap() != null) {
            Component[] componentsResult = new FlexWrapImpl().apply(this.getContainer(), this.getFlexConfig().getWrap(), this.getComponentsRoot(), this.getFlexConfig(), this.initialConfig);
            this.removeAllComponents();
            this.addNewComponents(componentsResult, false);
        }
        this.container.setIgnoreRepaint(true);
        initialConfig = true;
        this.updateComponents();
    }

    /**
     * Obtiene la configuración Flexbox asociada a este componente.
     *
     * @return La configuración Flexbox.
     */
    private FlexConfig getFlexConfig() {
        return this.flexConfig;
    }

    /**
     * Obtiene el componente de Swing asociado a esta instancia.
     *
     * @return El componente de Swing.
     */
    private JComponent getContainer() {
        return container;
    }

    /**
     * Obtiene los componentes raíz del contenedor.
     *
     * @return Un arreglo de componentes.
     */
    private Component[] getComponentsRoot() {
        return this.container.getComponents();
    }

    /**
     * Elimina todos los componentes del contenedor.
     */
    private void removeAllComponents() {
        for (Component component : this.container.getComponents()) {
            this.container.remove(component);
        }

    }

    /**
     * Agrega nuevos componentes al contenedor.
     *
     * @param newComponent
     *         Un arreglo de nuevos componentes.
     * @param isNewSetting
     *         Indica si la configuración es nueva.
     */
    private void addNewComponents(Component[] newComponent, Boolean isNewSetting) {
        for (Component component : newComponent) {
            this.container.add(component);
        }

        if (isNewSetting) {
            this.overrideDefaultSettings(newComponent, this.componentsDataHashMap);
        }

        Component lastComponent = this.container.getComponents()[this.container.getComponents().length - 1];
        int lastHeight = lastComponent.getY() + lastComponent.getHeight();
        if (lastHeight > this.container.getHeight()) {
            this.container.setPreferredSize(new Dimension(this.container.getWidth(), lastHeight));
        }


    }

    /**
     * Actualiza los componentes del contenedor, volviendo a validar y repintando.
     */
    private void updateComponents() {
        this.container.revalidate();
        this.container.repaint();
    }

    /**
     * Sobrescribe la configuración predeterminada de los componentes.
     *
     * @param components
     *         Un arreglo de componentes.
     * @param componentsDataHashMap
     *         Un mapa que almacena los datos de los componentes.
     */
    private void overrideDefaultSettings(Component[] components, HashMap<Component, ComponentsData> componentsDataHashMap) {
        if (!componentsDataHashMap.isEmpty()) {
            componentsDataHashMap.clear();
        }

        for (Component component : components) {
            ComponentsData componentsData = new ComponentsData();
            componentsData.positionX = component.getX();
            componentsData.positionY = component.getY();
            componentsData.sizeWidth = component.getWidth();
            componentsData.sizeHeight = component.getHeight();
            componentsDataHashMap.put(component, componentsData);
        }
    }

    /**
     * Establece el componente de Swing asociado a esta instancia.
     *
     * @param container
     *         El nuevo componente de Swing.
     */
    private void setContainer(JComponent container) {
        this.container = container;
    }

    /**
     * Establece la configuración Flexbox para este componente.
     *
     * @param flexConfig
     *         La nueva configuración Flexbox.
     */
    private void setFlexConfig(FlexConfig flexConfig) {
        this.flexConfig = flexConfig;
    }

    private JFrame getParentFrame() {
        return parentFrame;
    }

    /**
     * Espera el Frame padre
     * @param parentFrame JFrame parent
     */
    private void setParentFrame(JFrame parentFrame) {
        this.parentFrame = parentFrame;
    }

    /**
     * Clase interna que almacena los datos de configuración de un componente.
     */
    private class ComponentsData {
        public int sizeWidth = 0;
        public int sizeHeight = 0;
        public int positionX = 0;
        public int positionY = 0;
    }
}
