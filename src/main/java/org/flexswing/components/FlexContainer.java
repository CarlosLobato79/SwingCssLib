package org.flexswing.components;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

/**
 * Clase que representa un contenedor en FlexSwing que utiliza el modelo Flexbox.
 *
 * Un `FlexContainer` es un tipo de `FlexComponent` que puede contener otros
 * `FlexComponent`, incluidos otros `FlexContainer` y `FlexItem`. Este contenedor
 * aplica las reglas de distribución y alineación de Flexbox para organizar sus
 * elementos hijos.
 *
 * @see FlexComponent
 */
public class FlexContainer extends FlexComponent  {


    public FlexContainer(JComponent container, FlexConfig flexConfig) {
        super(container,flexConfig);
        evento(container);
    }


    public void evento(Container container) {
        this.getContainer().addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                System.out.println("Panel resized to: ");
                try {
                    // Revisa si las configuraciones fueron activadas para realizar el calculo
                    if (getSettingsActive()){
                        restoreDefaultSettings();
                        applyFlexboxSettings();
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }






}
