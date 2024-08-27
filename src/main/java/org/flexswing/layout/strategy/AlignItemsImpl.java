package org.flexswing.layout.strategy;

import org.flexswing.components.FlexConfig;
import org.flexswing.enums.container.AlignItemsEnum;
import org.flexswing.interfaces.FlexboxLayoutStrategy;
import sun.reflect.generics.reflectiveObjects.NotImplementedException;

import java.awt.Component;

public class AlignItemsImpl implements FlexboxLayoutStrategy<AlignItemsEnum> {
    @Override
    public Component[] apply(Component container, AlignItemsEnum estrategia, Component[] components, FlexConfig flexConfig,Boolean initialConfigApply) {
        switch (estrategia) {
            case FLEX_START:
                return this.flexStartColumn(container, components);
            case CENTER:
                return this.centerColum(container, components);
            case FLEX_END:
                return this.flexEnd(container, components);
            case BASELINE:
                return this.baseline(container, components);
            case STRETCH:
                return this.stretchColumn(container, components);
        }
        throw new NotImplementedException();
    }

    private Component[] flexStartColumn(Component container, Component[] components) {
        Component[] newComponents = new Component[components.length];
        for(int i = 0; i < components.length; i++) {
            Component newComponent = components[i];
            newComponent.setBounds(0, newComponent.getY(), newComponent.getWidth(), newComponent.getHeight());
            newComponents[i] = newComponent;
        }
        return newComponents;
    }

    private Component[] centerColum(Component container, Component[] components) {
        Component[] newComponents = new Component[components.length];
        int posicion;
        for(int i = 0; i < components.length; i++) {
            Component newComponent = components[i];
            posicion = (container.getWidth()/2) - (components[i].getWidth()/2);
            newComponent.setBounds(posicion, newComponent.getY(), newComponent.getWidth(), newComponent.getHeight());
            newComponents[i] = newComponent;
        }
        return newComponents;

    }
    private Component[] flexEnd(Component container, Component[] components) {
        Component[] newComponents = new Component[components.length];
        int posicion;
        for(int i = 0; i < components.length; i++) {
            Component newComponent = components[i];
            posicion = container.getWidth() - components[i].getWidth();
            newComponent.setBounds(posicion, newComponent.getY(), newComponent.getWidth(), newComponent.getHeight());
            newComponents[i] = newComponent;
        }
        return newComponents;
    }
    private Component[] baseline(Component container, Component[] components) {
        throw new NotImplementedException();
    }
    private Component[] stretchColumn(Component container, Component[] components) {
        Component[] newComponents = new Component[components.length];
        for(int i = 0; i < components.length; i++) {
            Component newComponent = components[i];
            newComponent.setBounds(newComponent.getX(), newComponent.getY(), container.getWidth(), newComponent.getHeight());
            newComponents[i] = newComponent;
        }
        return newComponents;
    }

}
