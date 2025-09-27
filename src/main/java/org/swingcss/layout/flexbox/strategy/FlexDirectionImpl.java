package org.swingcss.layout.flexbox.strategy;

import org.swingcss.algorithms.OrderingArray;
import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;
import sun.reflect.generics.reflectiveObjects.NotImplementedException;

import java.awt.*;

public class FlexDirectionImpl implements FlexboxLayoutStrategy<FlexDirection> {

    private OrderingArray orderingArray = new OrderingArray();

    @Override
    public Component[] apply(Component container, FlexDirection strategy, Component[] components, FlexConfig flexConfig, Boolean initialConfigApply) {
        switch (strategy) {
            case ROW:
                return this.row(container, components);
            case COLUMN:
                return this.column(container, components);
            case ROW_REVERSE:
                return this.rowReverse(container, components, initialConfigApply);
            case COLUMN_REVERSE:
                return this.columnReverse(container, components, initialConfigApply);
        }
        throw new NotImplementedException();
    }

    private Component[] row(Component container, Component[] components) {
        Component[] componentsCopy = new Component[components.length];
        int positionWitdh = 0;
        for (int i = 0; i < components.length; i++) {
            Component component = components[i];
            if (i > 0) {
                positionWitdh += components[i - 1].getWidth();
            }
            component.setBounds(positionWitdh, component.getY(), component.getWidth(), component.getHeight());
            componentsCopy[i] = component;
        }
        return componentsCopy;
    }

    private Component[] column(Component container, Component[] components) {

        Component[] componentsCopy = new Component[components.length];
        int positionWitdh = 0;
        int positionHeight = 0;
        for (int i = 0; i < components.length; i++) {
            Component component = components[i];
            if (i > 0) {
                positionHeight += components[i - 1].getHeight();

            }
            component.setBounds(positionWitdh, positionHeight, component.getWidth(), component.getHeight());
            componentsCopy[i] = component;
        }
        return componentsCopy;
    }

    private Component[] rowReverse(Component container, Component[] components, Boolean initialConfigApply) {
        Component[] componentsReverse;
        int maxWidthOfComponets = container.getWidth();
        //Invertimos
        if (!initialConfigApply) {
            componentsReverse = this.orderingArray.invert(components);
        } else {
            componentsReverse = components.clone();
        }
        for (int i = componentsReverse.length - 1; i >= 0; i--) {
            Component component = componentsReverse[i];
            maxWidthOfComponets -= componentsReverse[i].getWidth();
            component.setBounds(maxWidthOfComponets, component.getY(), component.getWidth(), component.getHeight());
            componentsReverse[i] = component;
        }

        return componentsReverse;
    }


    private Component[] columnReverse(Component container, Component[] components, Boolean initialConfigApply) {
        Component[] componentsReverse;
        int maxHeightOfComponents = container.getHeight();
        //Invertimos
        if (!initialConfigApply) {
            componentsReverse = OrderingArray.invert(components);
        } else {
            componentsReverse = components.clone();
        }

        //Ordenamos
        for (int i = componentsReverse.length - 1; i >= 0; i--) {
            Component component = componentsReverse[i];
            maxHeightOfComponents -= componentsReverse[i].getHeight();
            component.setBounds(0, maxHeightOfComponents, component.getWidth(), component.getHeight());
            componentsReverse[i] = component;
        }
        return componentsReverse;
    }
}
