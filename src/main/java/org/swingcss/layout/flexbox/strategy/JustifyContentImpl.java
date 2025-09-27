package org.swingcss.layout.flexbox.strategy;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.JustifyContent;
import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;

import java.awt.*;

public class JustifyContentImpl implements FlexboxLayoutStrategy<JustifyContent> {


    @Override
    public Component[] apply(Component container, JustifyContent strategy, Component[] components, FlexConfig flexConfig, Boolean initialConfigApply) {
        switch (strategy) {
            case CENTER:
                break;
            case SPACE_AROUND:

                if (flexConfig.getFlexDirection() == null || flexConfig.getFlexDirection().equals(FlexDirection.ROW) || flexConfig.getFlexDirection().equals(FlexDirection.ROW_REVERSE)) {
                    return this.spaceAroundRow(container, components);
                }

                if (flexConfig.getFlexDirection().equals(FlexDirection.COLUMN) || flexConfig.getFlexDirection().equals(FlexDirection.COLUMN_REVERSE)) {
                    return this.spaceAroundColumn(container, components);
                }

            case SPACE_BETWEEN:
                break;
        }

        return components;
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
        for (int i = 0; i < components.length; i++) {
            summatoryOfWidthOfComponents += components[i].getWidth();
            amountOfItemForCalc++;
            if (summatoryOfWidthOfComponents >= container.getWidth()) {
                thereIsOverflow = true;
                break;
            }
        }

        //      Overflow behavior
        if (thereIsOverflow) {

            spaceAroundCalc = (summatoryOfWidthOfComponents - container.getWidth()) / components.length;
            overflowItemSize = (int) Math.ceil((double) container.getWidth() / (components.length + 1));
        }

        if (!thereIsOverflow) {
            spaceAroundCalc = (int) Math.ceil((container.getWidth() - summatoryOfWidthOfComponents) / (amountOfItemForCalc + 1));
        }

        positionOfItemX = spaceAroundCalc;

        for (int i = 0; i < components.length; i++) {
            Component component = components[i];
            int componentWidth = (!thereIsOverflow) ? component.getWidth() : overflowItemSize;

            if (i > 0) {
                positionOfItemX += components[i - 1].getWidth() + spaceAroundCalc;
            }
            component.setBounds(positionOfItemX, component.getY(), componentWidth, component.getHeight());
            updateComponents[i] = component;
        }
        return updateComponents;
    }

    private Component[] spaceAroundColumn(Component container, Component[] components) {
        return null;
    }

}
