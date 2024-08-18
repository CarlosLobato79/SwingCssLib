package org.flexswing.layout.config;

import org.flexswing.enums.container.DirectionEnum;
import org.flexswing.layout.FlexboxLayoutStrategy;

import java.awt.*;

public class FlexDirectionImplement implements FlexboxLayoutStrategy<DirectionEnum> {


    @Override
    public Component[] apply(Component container, DirectionEnum estrategia, Component[] components) {

        switch (estrategia){
            case ROW:
                System.out.println("Esta es la estrategia ROW");
                break;
            case COLUMN:
                System.out.printf("Esta es la estrategia COLUMN");
                    break;
            case ROW_REVERSE:
                System.out.println("Esta es la estrategia ROW_REVERSE");
                break;
            case COLUMN_REVERSE:
                System.out.println("Esta es la estrategia COLUMN_REVERSE");
                break;
        }
        return null;
    }
}
