package org.flexswing.layout.strategy;

import org.flexswing.components.FlexConfig;
import org.flexswing.enums.container.FlexDirectionEnum;
import org.flexswing.enums.container.JustifyContentEnum;
import org.flexswing.interfaces.FlexboxLayoutStrategy;
import sun.reflect.generics.reflectiveObjects.NotImplementedException;

import java.awt.Component;

public class JustifyContentImpl implements FlexboxLayoutStrategy<JustifyContentEnum> {


    @Override
    public Component[] apply(Component container, JustifyContentEnum strategy, Component[] components, FlexConfig flexConfig,Boolean initialConfigApply) {
        switch (strategy){
            case CENTER:
                break;
            case SPACE_AROUND:

                if(flexConfig.getFlexDirection() == null || flexConfig.getFlexDirection().equals(FlexDirectionEnum.ROW) || flexConfig.getFlexDirection().equals(FlexDirectionEnum.ROW_REVERSE)){
                    return this.spaceAroundRow(container, components);
                }

                if(flexConfig.getFlexDirection().equals(FlexDirectionEnum.COLUMN) || flexConfig.getFlexDirection().equals(FlexDirectionEnum.COLUMN_REVERSE) ){
                    return this.spaceAroundColumn(container, components);
                }



            case SPACE_BETWEEN:
                break;
        }

        return components;
    }

    private Component[] spaceAroundColumn(Component container, Component[] components) {
        throw new NotImplementedException();
    }

    private Component[] spaceAroundRow(Component container, Component[] components) {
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
            spaceAroundCalc = (summatoryOfWidthOfComponents - container.getWidth()) / components.length;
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
