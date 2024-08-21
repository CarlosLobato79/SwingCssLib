package org.flexswing.layout.config;

import org.flexswing.enums.container.JustifyContentEnum;
import org.flexswing.layout.FlexboxLayoutStrategy;

import java.awt.*;

public class FlexJustifyContentImplement implements FlexboxLayoutStrategy<JustifyContentEnum> {


    @Override
    public Component[] apply(Component container, JustifyContentEnum strategy, Component[] components) {
        switch (strategy){
            case CENTER:
                break;
            case SPACE_AROUND:
                return this.spaceAround(container, components);
            case SPACE_BETWEEN:
                break;
        }

        return null;
    }

    public Component[] spaceAround(Component container, Component[] components) {
        Component[] updateComponents = new Component[components.length];
        int summatoryOfWidthOfComponents = 0;
        int spaceAroundCalc = 0;
        float amountOfItemForCalc = 0;
        int positionOfItemX;
        // Overflow Variables
        boolean thereIsOverflow = false;
        int overflowItemSize = 0;

//      full width summation of each child
        for(int i=0; i < components.length ; i++){
            summatoryOfWidthOfComponents += components[i].getWidth();
            amountOfItemForCalc++;
            if(summatoryOfWidthOfComponents >= container.getWidth()){
                thereIsOverflow = true;
                break;
            }
        }

        //      Overflow behavior
        if(thereIsOverflow){
            overflowItemSize = (int) Math.ceil(container.getWidth() / components.length);
        }
      
        if(!thereIsOverflow){
            spaceAroundCalc = (int) Math.ceil((container.getWidth() - summatoryOfWidthOfComponents) / (amountOfItemForCalc + 1));
        }

        positionOfItemX = spaceAroundCalc;

        for(int i=0; i < components.length; i++){
            Component component = components[i];
            int componentWidth = (!thereIsOverflow) ? component.getWidth() : overflowItemSize;
            if( i > 0 ){
                positionOfItemX += componentWidth + spaceAroundCalc;
            }
            component.setBounds(positionOfItemX,component.getY(),componentWidth,component.getHeight());
            updateComponents[i] = component;
        }
        return updateComponents;
    }

}
