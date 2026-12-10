package org.swingcss.layout.flexbox;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.config.flexbox.FlexItem;
import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.properties.flexbox.AlignItems;
import org.swingcss.properties.flexbox.AlignContent;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexWrap;
import org.swingcss.properties.flexbox.JustifyContent;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager2;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Layout manager used by {@code FlexJPanel}; no native Swing layout is required. */
public final class FlexLayout implements LayoutManager2 {
    private final FlexConfig config;
    private final PaddingConfig padding;
    private final Map<Component, FlexItem> items = new IdentityHashMap<>();

    public FlexLayout(FlexConfig config, PaddingConfig padding) {
        this.config = Objects.requireNonNull(config, "config");
        this.padding = padding == null ? new PaddingConfig(0, 0) : padding;
    }

    @Override public void addLayoutComponent(Component component, Object constraints) {
        if (constraints instanceof FlexItem) items.put(component, (FlexItem) constraints);
    }
    @Override public void addLayoutComponent(String name, Component component) { }
    @Override public void removeLayoutComponent(Component component) { items.remove(component); }
    @Override public void invalidateLayout(Container target) { }
    @Override public float getLayoutAlignmentX(Container target) { return 0.5f; }
    @Override public float getLayoutAlignmentY(Container target) { return 0.5f; }
    @Override public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override public Dimension preferredLayoutSize(Container parent) { return measure(parent, false); }
    @Override public Dimension minimumLayoutSize(Container parent) { return measure(parent, true); }

    private Dimension measure(Container parent, boolean minimum) {
        Insets insets = parent.getInsets();
        boolean row = direction() == FlexDirection.ROW || direction() == FlexDirection.ROW_REVERSE;
        long main = 0;
        int cross = 0;
        int count = 0;
        for (Component child : parent.getComponents()) {
            if (!child.isVisible()) continue;
            Dimension size = minimum ? child.getMinimumSize() : child.getPreferredSize();
            FlexItem item = items.get(child);
            int basis = item == null ? Math.max(0, row ? size.width : size.height)
                    : (minimum && item.getShrink() > 0 ? item.getMinimum() : item.getBasis());
            main = minimum && wrap() != FlexWrap.NOWRAP ? Math.max(main, basis) : main + basis;
            cross = Math.max(cross, row ? size.height : size.width);
            count++;
        }
        if (!minimum || wrap() == FlexWrap.NOWRAP) main += (long) Math.max(0, count - 1) * config.getGap();
        long width = row ? main : cross;
        long height = row ? cross : main;
        return new Dimension(
                dimension(width + insets.left + insets.right + padding.getPaddingLeft() + padding.getPaddingRight()),
                dimension(height + insets.top + insets.bottom + padding.getPaddingUp() + padding.getPaddingBottom()));
    }

    private int dimension(long size) {
        return (int) Math.max(0, Math.min(size, Integer.MAX_VALUE));
    }

    @Override public void layoutContainer(Container parent) {
        Insets insets = parent.getInsets();
        int x = insets.left + padding.getPaddingLeft();
        int y = insets.top + padding.getPaddingUp();
        int width = Math.max(0, parent.getWidth() - x - insets.right - padding.getPaddingRight());
        int height = Math.max(0, parent.getHeight() - y - insets.bottom - padding.getPaddingBottom());
        Component[] children = parent.getComponents();
        if (children.length == 0) return;

        boolean row = direction() == FlexDirection.ROW || direction() == FlexDirection.ROW_REVERSE;
        boolean reverse = direction() == FlexDirection.ROW_REVERSE || direction() == FlexDirection.COLUMN_REVERSE;
        int availableMain = row ? width : height;
        int availableCross = row ? height : width;
        int[] sizes = new int[children.length];
        int[] crosses = new int[children.length];
        FlexItem[] rules = new FlexItem[children.length];
        int count = 0;
        for (Component child : children) {
            if (!child.isVisible()) continue;
            Dimension preferred = child.getPreferredSize();
            FlexItem item = items.get(child);
            children[count] = child;
            rules[count] = item;
            sizes[count] = item == null ? Math.max(0, row ? preferred.width : preferred.height) : item.getBasis();
            crosses[count] = Math.max(0, row ? preferred.height : preferred.width);
            count++;
        }
        if (count == 0) return;
        FlexWrap wrapping = wrap();
        if (wrapping == FlexWrap.NOWRAP) {
            layoutLine(children, sizes, crosses, rules, 0, count, row, reverse, x, y, availableMain, availableCross);
            return;
        }

        List<Line> lines = new ArrayList<>();
        int start = 0;
        long used = 0;
        int cross = 0;
        int gap = config.getGap();
        for (int i = 0; i < count; i++) {
            if (i > start && used + gap + sizes[i] > availableMain) {
                lines.add(new Line(start, i, cross));
                start = i;
                used = 0;
                cross = 0;
            }
            used += sizes[i] + (i > start ? (long) gap : 0L);
            cross = Math.max(cross, crosses[i]);
        }
        lines.add(new Line(start, count, cross));
        long occupiedCross = (long) (lines.size() - 1) * gap;
        for (Line line : lines) occupiedCross += line.cross;
        double free = Math.max(0, availableCross - occupiedCross);
        AlignContent align = config.getAlignContent();
        double offset = 0;
        double extraGap = 0;
        double stretch = 0;
        if (align == AlignContent.CENTER) offset = free / 2;
        else if (align == AlignContent.END) offset = free;
        else if (align == AlignContent.BETWEEN && lines.size() > 1) extraGap = free / (lines.size() - 1);
        else if (align == AlignContent.AROUND) {
            extraGap = free / lines.size();
            offset = extraGap / 2;
        } else if (align == AlignContent.STRETCH) stretch = free / lines.size();

        boolean reverseCross = wrapping == FlexWrap.WRAP_REVERSE;
        for (Line line : lines) {
            double end = offset + line.cross + stretch;
            int position = (int) Math.round(reverseCross ? availableCross - end : offset);
            int extent = (int) (Math.round(end) - Math.round(offset));
            layoutLine(children, sizes, crosses, rules, line.start, line.end, row, reverse,
                    row ? x : x + position, row ? y + position : y, availableMain, extent);
            offset = end + gap + extraGap;
        }
    }

    private void layoutLine(Component[] children, int[] sizes, int[] crosses, FlexItem[] rules,
                            int start, int end, boolean row, boolean reverse, int x, int y,
                            int availableMain, int availableCross) {
        int count = end - start;
        long occupied = (long) (count - 1) * config.getGap();
        for (int i = start; i < end; i++) occupied += sizes[i];
        int free = (int) Math.max(0, distribute(sizes, rules, start, end, availableMain - occupied));
        JustifyContent justify = config.getJustifyContent();
        double offset = 0;
        double gap = config.getGap();
        if (justify == JustifyContent.CENTER) offset = free / 2.0;
        else if (justify == JustifyContent.FLEX_END) offset = free;
        else if (justify == JustifyContent.SPACE_BETWEEN && count > 1) gap += (double) free / (count - 1);
        else if (justify == JustifyContent.SPACE_AROUND) {
            double extra = (double) free / count;
            gap += extra;
            offset = extra / 2;
        } else if (justify == JustifyContent.SPACE_EVENLY) {
            offset = (double) free / (count + 1);
            gap += offset;
        }

        double cursor = reverse ? availableMain - offset : offset;
        AlignItems alignment = config.getAlignItems();
        int baseline = -1;
        int[] baselines = row && alignment == AlignItems.BASELINE ? new int[count] : null;
        if (baselines != null) {
            for (int i = start; i < end; i++) {
                baselines[i - start] = children[i].getBaseline(sizes[i], Math.min(availableCross, crosses[i]));
                baseline = Math.max(baseline, baselines[i - start]);
            }
        }
        for (int i = start; i < end; i++) {
            Component child = children[i];
            int main = sizes[i];
            if (reverse) cursor -= main;
            int cross = config.getAlignItems() == AlignItems.STRETCH
                    ? availableCross : Math.min(availableCross, crosses[i]);
            int crossOffset = baselines != null && baselines[i - start] >= 0
                    ? baseline - baselines[i - start] : crossOffset(alignment, availableCross, cross);
            int mainPosition = (int) Math.round(cursor);
            if (row) child.setBounds(x + mainPosition, y + crossOffset, main, cross);
            else child.setBounds(x + crossOffset, y + mainPosition, cross, main);
            if (reverse) cursor -= gap; else cursor += main + gap;
        }
    }

    private long distribute(int[] sizes, FlexItem[] rules, int start, int end, long free) {
        boolean growing = free > 0;
        while (free != 0) {
            double total = 0;
            for (int i = start; i < end; i++) total += weight(rules[i], sizes[i], growing);
            if (total == 0) break;
            long remaining = Math.abs(free);
            long applied = 0;
            double cumulative = 0;
            long previousShare = 0;
            for (int i = start; i < end; i++) {
                FlexItem item = rules[i];
                double weight = weight(item, sizes[i], growing);
                if (weight == 0) continue;
                cumulative += weight;
                long share = Math.round(remaining * (cumulative / total));
                int capacity = growing ? item.getMaximum() - sizes[i] : sizes[i] - item.getMinimum();
                int delta = (int) Math.min(capacity, share - previousShare);
                sizes[i] += growing ? delta : -delta;
                applied += delta;
                previousShare = share;
            }
            if (applied == 0) break;
            free += growing ? -applied : applied;
        }
        return free;
    }

    private double weight(FlexItem item, int size, boolean growing) {
        if (item == null) return 0;
        if (growing) return size < item.getMaximum() ? item.getGrow() : 0;
        return size > item.getMinimum() ? (double) item.getShrink() * item.getBasis() : 0;
    }

    private int crossOffset(AlignItems align, int available, int size) {
        if (align == AlignItems.CENTER) return Math.max(0, (available - size) / 2);
        if (align == AlignItems.FLEX_END) return Math.max(0, available - size);
        return 0;
    }

    private FlexDirection direction() {
        if (config.getFlexDirection() != null) return config.getFlexDirection();
        return config.getFlow() == null ? FlexDirection.ROW : config.getFlow().getDirection();
    }

    private FlexWrap wrap() {
        if (config.getWrap() != null) return config.getWrap();
        return config.getFlow() == null ? FlexWrap.NOWRAP : config.getFlow().getWrap();
    }

    private static final class Line {
        final int start;
        final int end;
        final int cross;

        Line(int start, int end, int cross) {
            this.start = start;
            this.end = end;
            this.cross = cross;
        }
    }
}
