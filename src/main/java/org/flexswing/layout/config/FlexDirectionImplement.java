package org.flexswing.layout.config;

import org.flexswing.enums.container.DirectionEnum;
import org.flexswing.layout.FlexboxLayoutStrategy;
import sun.reflect.generics.reflectiveObjects.NotImplementedException;

import java.awt.*;

public class FlexDirectionImplement implements FlexboxLayoutStrategy<DirectionEnum> {


    @Override
    public Component[] apply(Component container, DirectionEnum strategy, Component[] components) {
        Component[] newComponents = null;
        switch (strategy) {
            case ROW:
                newComponents = this.row(container,components);
                break;
            case COLUMN:
                newComponents = this.column(container,components);
                break;
            case ROW_REVERSE:
                newComponents = this.rowReverse(container, components);
                break;
            case COLUMN_REVERSE:
                newComponents = this.columnReverse(container, components);
                break;
        }
        return newComponents;
    }

    public Component[] row(Component container, Component[] components) {
        throw new NotImplementedException();
    }

    public Component[] column(Component container, Component[] components) {
        throw new NotImplementedException();
    }

    public Component[] rowReverse(Component container, Component[] components) {
        Component[] componentsCopy = new Component[components.length];
        int counter = 0;
        for (int i = components.length - 1; i >= 0; i--) {
            Component component = components[i];
            componentsCopy[counter] = component;
            counter++;
        }
        return componentsCopy;
    }


    public Component[] columnReverse(Component container, Component[] components) {
        return new Component[0];
    }
}
