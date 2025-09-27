package org.swingcss.layout.flexbox.strategy;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.properties.flexbox.FlexWrap;
import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;

import java.awt.*;

public class FlexWrapImpl implements FlexboxLayoutStrategy<FlexWrap> {
    @Override
    public Component[] apply(Component container, FlexWrap estrategia, Component[] components, FlexConfig flexConfig, Boolean initialConfigApply) {

        switch (estrategia) {
            case WRAP:
                return this.wrap(container, components);
            case WRAP_REVERSE:
                return this.wrapReverse(container, components);
            case NOWRAP:
                return this.nowrap(container, components);
        }
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private Component[] wrap(Component container, Component[] components) {
        throw new UnsupportedOperationException();
    }

    private Component[] wrapReverse(Component container, Component[] components) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private Component[] nowrap(Component container, Component[] components) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
