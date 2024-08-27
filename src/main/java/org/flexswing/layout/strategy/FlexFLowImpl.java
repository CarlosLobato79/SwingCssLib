package org.flexswing.layout.strategy;

import org.flexswing.components.FlexConfig;
import org.flexswing.enums.container.FlexFlowEnum;
import org.flexswing.interfaces.FlexboxLayoutStrategy;

import java.awt.Component;

public class FlexFLowImpl implements FlexboxLayoutStrategy<FlexFlowEnum> {

    private FlexDirectionImpl flexDirectionImpl = new FlexDirectionImpl();
    private FlexWrapImpl flexWrapImpl = new FlexWrapImpl();

    @Override
    public Component[] apply(Component container, FlexFlowEnum estrategia, Component[] components, FlexConfig flexConfig,Boolean initialConfigApply) {
//        switch (estrategia) {
//            case COLUMN_NOWRAP:
//                components = flexDirectionImpl.apply(container, FlexDirectionEnum.COLUMN,components,flexConfig,true);
//                components = flexWrapImpl.apply(container, FlexWrapEnum.NOWRAP,components,flexConfig,false);
//
//        }
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
