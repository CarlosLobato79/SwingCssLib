package org.swingcss.layout.flexbox;

import org.swingcss.config.flexbox.FlexConfig;

import java.awt.*;

public interface FlexboxLayoutStrategy<T extends Enum<T>> {

    Component[] apply(Component container, T estrategia, Component[] components, FlexConfig flexConfig, Boolean initialConfigApply);


}
