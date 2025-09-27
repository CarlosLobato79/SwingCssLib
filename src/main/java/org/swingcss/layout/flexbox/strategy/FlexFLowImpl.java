package org.swingcss.layout.flexbox.strategy;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.properties.flexbox.FlexFlow;
import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;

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
