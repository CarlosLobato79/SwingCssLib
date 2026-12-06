package org.swingcss.interfaces;

import org.swingcss.config.flexbox.FlexConfig;

import java.awt.*;

public interface FlexFlowStrategy <T extends Enum<T>>{
    Component[] apply(Component container, T estrategia, Component[] components, FlexConfig flexConfig, Boolean initialConfigApply) ;
}
