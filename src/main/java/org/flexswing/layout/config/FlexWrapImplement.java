package org.flexswing.layout.config;

import org.flexswing.enums.container.FlexWrapEnum;
import org.flexswing.layout.FlexboxLayoutStrategy;
import sun.reflect.generics.reflectiveObjects.NotImplementedException;

import java.awt.*;

public class FlexWrapImplement implements FlexboxLayoutStrategy<FlexWrapEnum> {
    @Override
    public Component[] apply(Component container, FlexWrapEnum estrategia, Component[] components) {
        Component[] newComponents = new Component[components.length];
        switch (estrategia){
            case WRAP:
                newComponents = this.wrap(container,components);
                break;
            case WRAP_REVERSE:
                newComponents = this.wrapReverse(container,components);
                break;
            case NOWRAP:
                newComponents = this.nowrap(container,components);
                break;
        }

        return newComponents;
    }

    public Component[] wrap(Component container,  Component[] components) {
        throw new NotImplementedException();
    }

    public Component[] nowrap(Component container,  Component[] components ) {
        throw new NotImplementedException();
    }

    public Component[] wrapReverse(Component container,  Component[] components) {
        throw new NotImplementedException();
    }
}
