package org.flexswing.components;

import org.flexswing.layout.config.FlexDirectionImplement;
import org.flexswing.layout.config.FlexJustifyContentImplement;

import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.EventListener;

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
public class FlexContainer extends FlexComponent {




    public FlexContainer(Container container, FlexConfig flexConfig) {
        super(container,flexConfig,container.getComponents());
        evento(container);
    }

    public void evento(Container container) {
        container.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                System.out.println("Panel resized to: ");
                try {

                    // Llamar al método al cambiar el tamaño
                    applyFlexboxSettings();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }






}
