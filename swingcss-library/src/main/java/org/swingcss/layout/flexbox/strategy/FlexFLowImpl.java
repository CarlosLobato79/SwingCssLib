package org.swingcss.layout.flexbox.strategy;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.properties.flexbox.FlexFlow;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexWrap;
import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;

import java.awt.*;

public class FlexFLowImpl implements FlexboxLayoutStrategy<FlexFlow> {

    private FlexDirectionImpl flexDirectionImpl = new FlexDirectionImpl();
    private FlexWrapImpl flexWrapImpl = new FlexWrapImpl();

    @Override
    public Component[] apply(Component container, FlexFlow estrategia, Component[] components, FlexConfig flexConfig, Boolean initialConfigApply) {
        FlexDirection direction = flexConfig.isFlexDirectionSet()
                ? flexConfig.getFlexDirection()
                : estrategia.getDirection();
        FlexWrap wrap = flexConfig.isWrapSet() ? flexConfig.getWrap() : estrategia.getWrap();

        FlexConfig effectiveConfig = new FlexConfig.Builder()
                .setFlexDirection(direction)
                .setWrap(wrap)
                .setAlignItems(flexConfig.getAlignItems())
                .setAlignContent(flexConfig.getAlignContent())
                .setJustifyContent(flexConfig.getJustifyContent())
                .setFlow(estrategia)
                .build();

        Component[] result = flexDirectionImpl.apply(container, direction, components, effectiveConfig, initialConfigApply);
        return flexWrapImpl.apply(container, wrap, result, effectiveConfig, initialConfigApply);
    }
}
