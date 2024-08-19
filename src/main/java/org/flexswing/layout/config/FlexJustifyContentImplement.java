package org.flexswing.layout.config;

import org.flexswing.enums.container.JustifyContentEnum;
import org.flexswing.layout.FlexboxLayoutStrategy;

import java.awt.*;

public class FlexJustifyContentImplement implements FlexboxLayoutStrategy<JustifyContentEnum> {


    @Override
    public Component[] apply(Component container, JustifyContentEnum estrategia, Component[] components) {
        switch (estrategia){
            case CENTER:
                break;
            case SPACE_AROUND:
                return this.spaceAround(container, components);
            case SPACE_BETWEEN:
                break;
        }

        return null;
    }

    public Component[] spaceAround(Component container, Component[] components) {
        int containerWidth = container.getWidth();
        int totalComponentWidth = 0;
        int componentCount = components.length;
        boolean overflow = false;
        int componentWidth = 0;
        float spaceAround;

        // Calcular el ancho total de los componentes
        for (Component component : components) {
            totalComponentWidth += component.getWidth();
        }

        // Verificar si hay overflow
        if (totalComponentWidth > containerWidth) {
            overflow = true;
            System.out.println("Hay overflow");
        }

        if (!overflow) {
            // Espacio entre componentes en caso de no overflow
            spaceAround = (containerWidth - totalComponentWidth) / (float) (componentCount + 1);
            System.out.println("Calculando space around sin overflow");
        } else {
            // Recalcular tamaño de los componentes en caso de overflow
            componentWidth = containerWidth / componentCount;
            spaceAround = 0;
            System.out.println("Calculando space around overflow");
            System.out.println("Recalculando el tamaño del texto: " + componentWidth);
        }

        float position = spaceAround;
        for (Component component : components) {
            int width = overflow ? componentWidth : component.getWidth();

            // Establecer el tamaño y la posición del componente
            component.setBounds((int) position, component.getY() , width, component.getHeight());

            // Actualizar la posición para el siguiente componente
            position += width + spaceAround;
        }

        return components;
    }

}
