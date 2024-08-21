package org.flexswing.components;


import org.flexswing.layout.config.FlexDirectionImplement;
import org.flexswing.layout.config.FlexJustifyContentImplement;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

/**
 * Clase base abstracta para componentes en FlexSwing que se comportan según el modelo Flexbox.
 * Esta clase define propiedades y métodos comunes que deben ser implementados por
 * todos los componentes que siguen el modelo Flexbox. Puede ser extendida por contenedores
 * (`FlexContainer`) y elementos individuales (`FlexItem`), proporcionando una base para
 * implementar la lógica específica del modelo Flexbox.
 * @see FlexContainer
 */
public abstract class FlexComponent   {

    private JComponent container;
    private FlexConfig flexConfig;
    private Boolean initialConfig = false;//Analiza los posibles candidatos para el recalculo
    private Boolean settingsActive = false;
    private final HashMap<Component, ComponentsData> componentsDataHashMap = new HashMap<>();
    /**
     * Constructor que inicializa el componente con la configuración Flexbox.
     *
     * @param container El componente de Swing asociado.
     * @param flexConfig La configuración Flexbox para el componente.
     */
    public FlexComponent(JComponent container, FlexConfig flexConfig) {
        container.setLayout(null);
        this.container = container;
        this.flexConfig = flexConfig;
        for (Component component : container.getComponents()) {
            component.setBounds(component.getX(), 0, component.getWidth(), component.getHeight());
            ComponentsData componentsData = new ComponentsData();
            componentsData.positionX = component.getX();
            componentsData.positionY = component.getY();
            componentsData.sizeWidth = component.getWidth();
            componentsData.sizeHeight = component.getHeight();
            componentsDataHashMap.put(component, componentsData);
        }
    }

    public void restoreDefaultSettings(){
        for (Component component : container.getComponents()) {
            ComponentsData componentsData = componentsDataHashMap.get(component);
            component.setBounds(componentsData.positionX,componentsData.positionY ,componentsData.sizeWidth, componentsData.sizeHeight);
        }
        this.updateComponents();
    }

    public Boolean getSettingsActive() {
        return this.settingsActive;
    }

    public synchronized void  applyFlexboxSettings()  {
        this.settingsActive = true;
        this.container.setVisible(false);
        if(this.getFlexConfig().getAlignContent() != null){

        }

        if(this.getFlexConfig().getDirection() != null && !this.initialConfig){

            Component[] componentsResult =  new FlexDirectionImplement().apply(this.getContainer(),this.getFlexConfig().getDirection(),this.getComponentsRoot());
            this.removeAllComponents();
            this.addNewComponent(componentsResult);
        }

        if(this.getFlexConfig().getJustifyContent() != null){
            Component[] componentsResult = new FlexJustifyContentImplement().apply(this.getContainer(),this.getFlexConfig().getJustifyContent(),this.getComponentsRoot());
            this.removeAllComponents();
            this.addNewComponent(componentsResult);
        }


        if(this.getFlexConfig().getAlignItems() != null){

        }

        if(this.getFlexConfig().getFlexBoxFlow() != null){

        }

        if(this.getFlexConfig().getFlexboxWrap() != null){

        }

        initialConfig = true;
        this.updateComponents();
        this.container.setVisible(true);

    }


    /**
     * Obtiene el componente de Swing asociado a esta instancia.
     *
     * @return El componente de Swing.
     */
    public JComponent getContainer() {
        return container;
    }

    /**
     * Establece el componente de Swing asociado a esta instancia.
     *
     * @param container El nuevo componente de Swing.
     */
    public void setContainer(JComponent container) {
        this.container = container;
    }

    /**
     * Obtiene la configuración Flexbox asociada a este componente.
     *
     * @return La configuración Flexbox.
     */
    public FlexConfig getFlexConfig() {
        return flexConfig;
    }

    /**
     * Establece la configuración Flexbox para este componente.
     *
     * @param flexConfig La nueva configuración Flexbox.
     */
    public void setFlexConfig(FlexConfig flexConfig) {
        this.flexConfig = flexConfig;
    }

    public void updateComponents(){
        this.container.revalidate();
        this.container.repaint();
    }
    public void removeAllComponents() {
        for(Component component : this.container.getComponents()){
            this.container.remove(component);
        }

    }

    public void addNewComponent(Component[] newComponent) {
        for (Component component : newComponent) {
            this.container.add(component);
        }
    }

    public Component[] getComponentsRoot() {
        return this.container.getComponents();
//        return componentsRoot;
    }


    private static class ComponentsData {
        public int sizeWidth = 0;
        public int sizeHeight = 0;
        public int positionX = 0;
        public int positionY = 0;
    }


}

