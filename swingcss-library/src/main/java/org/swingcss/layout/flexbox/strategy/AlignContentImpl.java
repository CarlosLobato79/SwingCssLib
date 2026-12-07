package org.swingcss.layout.flexbox.strategy;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;
import org.swingcss.properties.flexbox.AlignContent;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexWrap;

import java.awt.Component;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Positions wrapped flex lines on the cross axis. */
public class AlignContentImpl implements FlexboxLayoutStrategy<AlignContent> {

    @Override
    public Component[] apply(Component container, AlignContent alignment, Component[] components,
                             FlexConfig config, Boolean initialConfigApply) {
        FlexDirection direction = config.getFlexDirection();
        boolean row = direction == null || direction == FlexDirection.ROW || direction == FlexDirection.ROW_REVERSE;
        boolean reverseCross = config.getWrap() == FlexWrap.WRAP_REVERSE;
        int crossLimit = row ? container.getHeight() : container.getWidth();
        List<Line> lines = collectLines(components, row);
        if (lines.size() < 2) return components;

        lines.sort(Comparator.comparingInt(line -> line.position));
        if (reverseCross) {
            java.util.Collections.reverse(lines);
        }

        int occupied = 0;
        for (Line line : lines) occupied += line.size;
        int free = Math.max(0, crossLimit - occupied);
        double offset = 0;
        double gap = 0;
        double stretch = 0;
        switch (alignment) {
            case CENTER:
                offset = free / 2.0;
                break;
            case END:
                offset = free;
                break;
            case BETWEEN:
                if (lines.size() > 1) gap = (double) free / (lines.size() - 1);
                break;
            case AROUND:
                gap = (double) free / lines.size();
                offset = gap / 2.0;
                break;
            case STRETCH:
                stretch = (double) free / lines.size();
                break;
            case START:
            default:
                break;
        }

        double cursor = reverseCross ? crossLimit - offset : offset;
        for (Line line : lines) {
            int newLineSize = line.size + (int) Math.floor(stretch);
            int targetPosition;
            if (reverseCross) {
                cursor -= newLineSize;
                targetPosition = (int) Math.round(cursor);
            } else {
                targetPosition = (int) Math.round(cursor);
            }

            int delta = targetPosition - line.position;
            for (Component component : line.components) {
                int newCrossSize = row ? component.getHeight() : component.getWidth();
                if (alignment == AlignContent.STRETCH) newCrossSize = newLineSize;
                if (row) {
                    component.setBounds(component.getX(), component.getY() + delta, component.getWidth(), newCrossSize);
                } else {
                    component.setBounds(component.getX() + delta, component.getY(), newCrossSize, component.getHeight());
                }
            }

            if (!reverseCross) cursor += newLineSize + gap;
            else cursor -= gap;
        }
        return components;
    }

    private List<Line> collectLines(Component[] components, boolean row) {
        List<Line> lines = new ArrayList<>();
        for (Component component : components) {
            int position = row ? component.getY() : component.getX();
            Line line = null;
            for (Line candidate : lines) {
                if (candidate.position == position) {
                    line = candidate;
                    break;
                }
            }
            if (line == null) {
                line = new Line(position);
                lines.add(line);
            }
            line.components.add(component);
            line.size = Math.max(line.size, row ? component.getHeight() : component.getWidth());
        }
        return lines;
    }

    private static final class Line {
        private final int position;
        private final List<Component> components = new ArrayList<>();
        private int size;

        private Line(int position) {
            this.position = position;
        }
    }
}
