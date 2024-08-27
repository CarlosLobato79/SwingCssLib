package org.flexswing.interfaces;

import org.flexswing.components.FlexConfig;

import java.awt.*;

public interface FlexboxLayoutStrategy<T extends Enum<T>> {

    Component[] apply(Component container, T estrategia, Component[] components, FlexConfig flexConfig,Boolean initialConfigApply) ;


}
