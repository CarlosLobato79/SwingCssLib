package org.flexswing.layout;

import org.flexswing.components.FlexContainer;

import java.awt.*;

public interface FlexboxLayoutStrategy<T extends Enum<T>> {

    Component[] apply(Component container, T estrategia, Component[] components);
}
