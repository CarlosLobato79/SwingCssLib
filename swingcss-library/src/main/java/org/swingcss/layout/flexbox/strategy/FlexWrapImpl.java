package org.swingcss.layout.flexbox.strategy;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.properties.flexbox.FlexWrap;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FlexWrapImpl implements FlexboxLayoutStrategy<FlexWrap> {
    @Override
    public Component[] apply(Component container, FlexWrap estrategia, Component[] components, FlexConfig flexConfig, Boolean initialConfigApply) {

        switch (estrategia) {
            case WRAP:
                return this.wrap(container, components, flexConfig);
            case WRAP_REVERSE:
                return this.wrapReverse(container, components, flexConfig);
            case NOWRAP:
                return this.nowrap(container, components);
        }
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private Component[] wrap(Component container, Component[] components, FlexConfig config) {
        return layoutWrapped(container, components, config, false);
    }

    private Component[] wrapReverse(Component container, Component[] components, FlexConfig config) {
        return layoutWrapped(container, components, config, true);
    }

    private Component[] nowrap(Component container, Component[] components) {
        return components;
    }

    private Component[] layoutWrapped(Component container, Component[] components, FlexConfig config, boolean reverseCrossAxis) {
        if (components.length == 0) {
            return components;
        }

        FlexDirection direction = config.getFlexDirection();
        boolean row = direction == null || direction == FlexDirection.ROW || direction == FlexDirection.ROW_REVERSE;
        boolean reverseMainAxis = direction == FlexDirection.ROW_REVERSE || direction == FlexDirection.COLUMN_REVERSE;
        int mainLimit = row ? container.getWidth() : container.getHeight();
        int crossLimit = row ? container.getHeight() : container.getWidth();

        List<List<Component>> lines = new ArrayList<>();
        List<Component> line = new ArrayList<>();
        int lineMainSize = 0;
        for (Component component : components) {
            int itemMainSize = row ? component.getWidth() : component.getHeight();
            if (!line.isEmpty() && lineMainSize + itemMainSize > mainLimit) {
                lines.add(line);
                line = new ArrayList<>();
                lineMainSize = 0;
            }
            line.add(component);
            lineMainSize += itemMainSize;
        }
        if (!line.isEmpty()) {
            lines.add(line);
        }

        int crossOffset = reverseCrossAxis ? crossLimit : 0;
        for (List<Component> currentLine : lines) {
            int lineCrossSize = 0;
            for (Component component : currentLine) {
                lineCrossSize = Math.max(lineCrossSize, row ? component.getHeight() : component.getWidth());
            }

            if (reverseCrossAxis) {
                crossOffset -= lineCrossSize;
            }
            int mainOffset = reverseMainAxis ? mainLimit : 0;
            for (Component component : currentLine) {
                int mainSize = row ? component.getWidth() : component.getHeight();
                if (reverseMainAxis) {
                    mainOffset -= mainSize;
                }
                int x = row ? mainOffset : crossOffset;
                int y = row ? crossOffset : mainOffset;
                component.setLocation(x, y);
                if (!reverseMainAxis) {
                    mainOffset += mainSize;
                }
            }

            if (!reverseCrossAxis) {
                crossOffset += lineCrossSize;
            }
        }
        return components;
    }
}
