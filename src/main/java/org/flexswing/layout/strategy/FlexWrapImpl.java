package org.flexswing.layout.strategy;

import org.flexswing.components.FlexConfig;
import org.flexswing.enums.container.FlexWrapEnum;
import org.flexswing.interfaces.FlexboxLayoutStrategy;
import sun.reflect.generics.reflectiveObjects.NotImplementedException;

import java.awt.Component;

public class FlexWrapImpl implements FlexboxLayoutStrategy<FlexWrapEnum> {
    @Override
    public Component[] apply(Component container, FlexWrapEnum estrategia, Component[] components, FlexConfig flexConfig,Boolean initialConfigApply) {

        switch (estrategia){
            case WRAP:
                 return this.wrap(container,components);
            case WRAP_REVERSE:
                return this.wrapReverse(container,components);
            case NOWRAP:
                return this.nowrap(container,components);
        }
        throw new NotImplementedException();
    }

    private Component[] wrap(Component container,  Component[] components) {
        throw new NotImplementedException();
    }

    private Component[] nowrap(Component container,  Component[] components ) {
        throw new NotImplementedException();
    }

    private Component[] wrapReverse(Component container,  Component[] components) {
        throw new NotImplementedException();
    }
}
