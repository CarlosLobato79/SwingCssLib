package org.flexswing.components;


import org.flexswing.layout.config.FlexDirectionImplement;
import org.flexswing.layout.config.FlexJustifyContentImplement;

import java.awt.*;

/**
 * Clase base abstracta para componentes en FlexSwing que se comportan según el modelo Flexbox.
 *
 * Esta clase define propiedades y métodos comunes que deben ser implementados por
 * todos los componentes que siguen el modelo Flexbox. Puede ser extendida por contenedores
 * (`FlexContainer`) y elementos individuales (`FlexItem`), proporcionando una base para
 * implementar la lógica específica del modelo Flexbox.
 *
 * @see FlexContainer
 */
public abstract class FlexComponent{

    private Container container;
    private Component[] componentsRoot;
    private FlexConfig flexConfig;
    private int parentWidth;
    private int parentHeight;

    /**
     * Constructor que inicializa el componente con la configuración Flexbox.
     *
     * @param container El componente de Swing asociado.
     * @param flexConfig La configuración Flexbox para el componente.
     */
    public FlexComponent(Container container, FlexConfig flexConfig,Component[] componentsRoot) {
        container.setLayout(null);
        this.container = container;
        this.flexConfig = flexConfig;
        this.componentsRoot = componentsRoot;
    }

    public void applyFlexboxSettings() {

        if(this.getFlexConfig().getAlignContent() != null){
            System.out.println("Align content: " + this.getFlexConfig().getAlignContent());
        }

        if(this.getFlexConfig().getDirection() != null){
            new FlexDirectionImplement().apply(this.getContainer(),this.getFlexConfig().getDirection(),this.getComponentsRoot());
        }

        if(this.getFlexConfig().getJustifyContent() != null){
            Component[] componentsResult = new FlexJustifyContentImplement().apply(this.getContainer(),this.getFlexConfig().getJustifyContent(),this.getComponentsRoot());

            System.out.println("Pues este es el resultado: " + componentsResult.length);
            this.removeAllComponents();
            this.updateComponents();
            System.out.println("Componente guardados");
            for(int i=0; i<componentsResult.length; i++){
                this.addNewComponent(componentsResult[i]);
            }
            this.updateComponents();
        }

        if(this.getFlexConfig().getJustifyContent() != null){

        }

        if(this.getFlexConfig().getAlignItems() != null){

        }

        if(this.getFlexConfig().getFlexBoxFlow() != null){

        }

        if(this.getFlexConfig().getFlexboxWrap() != null){

        }

    }
    /**
     * Obtiene el componente de Swing asociado a esta instancia.
     *
     * @return El componente de Swing.
     */
    public Component getContainer() {
        return container;
    }

    /**
     * Establece el componente de Swing asociado a esta instancia.
     *
     * @param container El nuevo componente de Swing.
     */
    public void setContainer(Container container) {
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

    /**
     * Obtiene el ancho del componente padre.
     *
     * @return El ancho del componente padre.
     */
    public int getParentWidth() {
        return this.parentWidth;
    }

    /**
     * Obtiene la altura del componente padre.
     *
     * @return La altura del componente padre.
     */
    public int getParentHeight() {
        return this.parentHeight;
    }

    public void updateComponents(){
        this.container.revalidate();
        this.container.repaint();
    }
    public void removeAllComponents() {
        this.container.removeAll();
    }

    public void addNewComponent(Component component) {
        this.container.add(component);
    }

    public Component[] getComponentsRoot() {
        return componentsRoot;
    }

}
