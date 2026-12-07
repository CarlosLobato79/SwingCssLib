package org.swingcss.layout.flexbox.strategy;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;
import org.swingcss.properties.flexbox.AlignItems;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexWrap;

import java.awt.Component;
import java.util.ArrayList;
import java.util.List;

/** Aligns children on the cross axis of each flex line. */
public class AlignItemsImpl implements FlexboxLayoutStrategy<AlignItems> {

    @Override
    public Component[] apply(Component container, AlignItems alignment, Component[] components,
                             FlexConfig config, Boolean initialConfigApply) {
        FlexDirection direction = config.getFlexDirection();
        boolean row = direction == null || direction == FlexDirection.ROW || direction == FlexDirection.ROW_REVERSE;
        boolean wrapped = config.getWrap() != null && config.getWrap() != FlexWrap.NOWRAP;
        List<List<Component>> lines = groupLines(components, row, wrapped);

        for (List<Component> line : lines) {
            int lineCrossStart = Integer.MAX_VALUE;
            int lineCrossSize = 0;
            int maxBaseline = -1;
            for (Component component : line) {
                int crossStart = row ? component.getY() : component.getX();
                int crossSize = row ? component.getHeight() : component.getWidth();
                lineCrossStart = Math.min(lineCrossStart, crossStart);
                lineCrossSize = Math.max(lineCrossSize, crossSize);
                if (alignment == AlignItems.BASELINE && row) {
                    try {
                        maxBaseline = Math.max(maxBaseline, component.getBaseline(component.getWidth(), component.getHeight()));
                    } catch (UnsupportedOperationException ignored) {
                        // Components without baseline support are aligned at the line start.
                    }
                }
            }

            if (!wrapped) {
                lineCrossStart = 0;
                lineCrossSize = row ? container.getHeight() : container.getWidth();
            }

            for (Component component : line) {
                int crossSize = row ? component.getHeight() : component.getWidth();
                int crossPosition;
                int newCrossSize = crossSize;
                switch (alignment) {
                    case CENTER:
                        crossPosition = lineCrossStart + (lineCrossSize - crossSize) / 2;
                        break;
                    case FLEX_END:
                        crossPosition = lineCrossStart + lineCrossSize - crossSize;
                        break;
                    case STRETCH:
                        crossPosition = lineCrossStart;
                        newCrossSize = lineCrossSize;
                        break;
                    case BASELINE:
                        if (row) {
                            int baseline;
                            try {
                                baseline = component.getBaseline(component.getWidth(), component.getHeight());
                            } catch (UnsupportedOperationException ignored) {
                                baseline = -1;
                            }
                            crossPosition = baseline >= 0 && maxBaseline >= 0
                                    ? lineCrossStart + maxBaseline - baseline
                                    : lineCrossStart;
                        } else {
                            crossPosition = lineCrossStart;
                        }
                        break;
                    case FLEX_START:
                    default:
                        crossPosition = lineCrossStart;
                }

                if (row) {
                    component.setBounds(component.getX(), crossPosition, component.getWidth(), newCrossSize);
                } else {
                    component.setBounds(crossPosition, component.getY(), newCrossSize, component.getHeight());
                }
            }
        }
        return components;
    }

    private List<List<Component>> groupLines(Component[] components, boolean row, boolean wrapped) {
        List<List<Component>> lines = new ArrayList<>();
        if (!wrapped) {
            List<Component> oneLine = new ArrayList<>();
            for (Component component : components) oneLine.add(component);
            if (!oneLine.isEmpty()) lines.add(oneLine);
            return lines;
        }

        for (Component component : components) {
            int crossPosition = row ? component.getY() : component.getX();
            List<Component> matchingLine = null;
            for (List<Component> line : lines) {
                Component first = line.get(0);
                if ((row ? first.getY() : first.getX()) == crossPosition) {
                    matchingLine = line;
                    break;
                }
            }
            if (matchingLine == null) {
                matchingLine = new ArrayList<>();
                lines.add(matchingLine);
            }
            matchingLine.add(component);
        }
        return lines;
    }
}
