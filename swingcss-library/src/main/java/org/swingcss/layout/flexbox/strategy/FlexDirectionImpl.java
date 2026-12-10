package org.swingcss.layout.flexbox.strategy;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;
import org.swingcss.properties.flexbox.FlexDirection;

import java.awt.Component;

/** Places the children on the main axis without changing their logical order. */
public class FlexDirectionImpl implements FlexboxLayoutStrategy<FlexDirection> {

    @Override
    public Component[] apply(Component container, FlexDirection direction, Component[] components,
                             FlexConfig config, Boolean initialConfigApply) {
        boolean row = direction == FlexDirection.ROW || direction == FlexDirection.ROW_REVERSE;
        boolean reverse = direction == FlexDirection.ROW_REVERSE || direction == FlexDirection.COLUMN_REVERSE;
        int cursor = reverse ? (row ? container.getWidth() : container.getHeight()) : 0;

        for (Component component : components) {
            int mainSize = row ? component.getWidth() : component.getHeight();
            if (reverse) {
                cursor -= mainSize;
            }
            component.setLocation(row ? cursor : 0, row ? 0 : cursor);
            if (!reverse) {
                cursor += mainSize;
            }
        }
        return components;
    }
}
