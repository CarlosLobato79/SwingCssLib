package org.flexswing.interfaces;

import org.flexswing.components.FlexConfig;
import org.flexswing.enums.container.FlexFlowEnum;

import java.awt.*;

public interface FlexFlowStrategy <T extends Enum<T>>{
    Component[] apply(Component container, T estrategia, Component[] components, FlexConfig flexConfig, Boolean initialConfigApply) ;
}
