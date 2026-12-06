package org.swingcss.layout.flexbox.strategy;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexWrap;
import org.swingcss.properties.flexbox.JustifyContent;

import java.awt.Component;
import java.util.ArrayList;
import java.util.List;

/** Distributes free space along the main axis, independently for each flex line. */
public class JustifyContentImpl implements FlexboxLayoutStrategy<JustifyContent> {

    @Override
    public Component[] apply(Component container, JustifyContent alignment, Component[] components,
                             FlexConfig config, Boolean initialConfigApply) {
        FlexDirection direction = config.getFlexDirection();
        boolean row = direction == null || direction == FlexDirection.ROW || direction == FlexDirection.ROW_REVERSE;
        boolean reverse = direction == FlexDirection.ROW_REVERSE || direction == FlexDirection.COLUMN_REVERSE;
        boolean wrapped = config.getWrap() != null && config.getWrap() != FlexWrap.NOWRAP;
        int mainLimit = row ? container.getWidth() : container.getHeight();

        for (List<Component> line : groupLines(components, row, wrapped)) {
            if (line.isEmpty()) continue;
            int occupied = 0;
            for (Component component : line) occupied += row ? component.getWidth() : component.getHeight();
            int free = Math.max(0, mainLimit - occupied);
            int count = line.size();
            double gap = 0;
            double offset = 0;

            switch (alignment) {
                case CENTER:
                    offset = free / 2.0;
                    break;
                case FLEX_END:
                    offset = free;
                    break;
                case SPACE_BETWEEN:
                    if (count > 1) gap = (double) free / (count - 1);
                    break;
                case SPACE_AROUND:
                    if (count > 0) {
                        gap = (double) free / count;
                        offset = gap / 2.0;
                    }
                    break;
                case SPACE_EVENLY:
                    gap = (double) free / (count + 1);
                    offset = gap;
                    break;
                case FLEX_START:
                default:
                    break;
            }

            double cursor = reverse ? mainLimit - offset : offset;
            for (Component component : line) {
                int size = row ? component.getWidth() : component.getHeight();
                int position;
                if (reverse) {
                    cursor -= size;
                    position = (int) Math.round(cursor);
                    cursor -= gap;
                } else {
                    position = (int) Math.round(cursor);
                    cursor += size + gap;
                }
                component.setLocation(row ? position : component.getX(), row ? component.getY() : position);
            }
        }
        return components;
    }

    private List<List<Component>> groupLines(Component[] components, boolean row, boolean wrapped) {
        List<List<Component>> lines = new ArrayList<>();
        if (!wrapped) {
            List<Component> line = new ArrayList<>();
            for (Component component : components) line.add(component);
            if (!line.isEmpty()) lines.add(line);
            return lines;
        }
        for (Component component : components) {
            int crossPosition = row ? component.getY() : component.getX();
            List<Component> line = null;
            for (List<Component> candidate : lines) {
                Component first = candidate.get(0);
                if ((row ? first.getY() : first.getX()) == crossPosition) {
                    line = candidate;
                    break;
                }
            }
            if (line == null) {
                line = new ArrayList<>();
                lines.add(line);
            }
            line.add(component);
        }
        return lines;
    }
}
