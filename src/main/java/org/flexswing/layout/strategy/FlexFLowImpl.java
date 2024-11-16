package org.flexswing.layout.strategy;

import org.flexswing.components.FlexConfig;
import org.flexswing.enums.container.FlexFlow;
import org.flexswing.interfaces.FlexboxLayoutStrategy;

import java.awt.*;

public class FlexFLowImpl implements FlexboxLayoutStrategy<FlexFlow> {

    private FlexDirectionImpl flexDirectionImpl = new FlexDirectionImpl();
    private FlexWrapImpl flexWrapImpl = new FlexWrapImpl();

    @Override
    public Component[] apply(Component container, FlexFlow estrategia, Component[] components, FlexConfig flexConfig, Boolean initialConfigApply) {
//        switch (estrategia) {
//            case COLUMN_NOWRAP:
//                components = flexDirectionImpl.apply(container, FlexDirection.COLUMN,components,flexConfig,true);
//                components = flexWrapImpl.apply(container, FlexWrap.NOWRAP,components,flexConfig,false);
//
//        }
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
