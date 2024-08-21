package org.flexswing.layout.config;

import org.flexswing.enums.container.AlignItemsEnum;
import org.flexswing.layout.FlexboxLayoutStrategy;

import java.awt.*;

public class FlexAlignItemsImplements implements FlexboxLayoutStrategy<AlignItemsEnum> {
    @Override
    public Component[] apply(Component container, AlignItemsEnum estrategia, Component[] components) {
        return new Component[0];
    }
}
