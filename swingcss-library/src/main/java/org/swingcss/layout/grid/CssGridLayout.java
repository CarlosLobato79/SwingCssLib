package org.swingcss.layout.grid;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager2;
import java.awt.ComponentOrientation;
import java.util.Objects;

/**
 * A responsive, equal-cell grid layout with a fixed number of columns and CSS-style gaps.
 * Components are placed left-to-right, then top-to-bottom.
 */
public final class CssGridLayout implements LayoutManager2 {
    private final int columns;
    private final int horizontalGap;
    private final int verticalGap;

    public CssGridLayout(int columns) { this(columns, 0, 0); }

    public CssGridLayout(int columns, int horizontalGap, int verticalGap) {
        if (columns < 1) throw new IllegalArgumentException("columns must be at least 1");
        if (horizontalGap < 0 || verticalGap < 0) throw new IllegalArgumentException("gaps cannot be negative");
        this.columns = columns;
        this.horizontalGap = horizontalGap;
        this.verticalGap = verticalGap;
    }

    public int getColumns() { return columns; }
    public int getHorizontalGap() { return horizontalGap; }
    public int getVerticalGap() { return verticalGap; }

    @Override public void addLayoutComponent(Component component, Object constraints) {
        Objects.requireNonNull(component, "component");
    }
    @Override public void addLayoutComponent(String name, Component component) { }
    @Override public void removeLayoutComponent(Component component) { }
    @Override public float getLayoutAlignmentX(Container target) { return 0.5f; }
    @Override public float getLayoutAlignmentY(Container target) { return 0.5f; }
    @Override public void invalidateLayout(Container target) { }
    @Override public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override public Dimension preferredLayoutSize(Container parent) { return sizeFor(parent, false, columns); }
    @Override public Dimension minimumLayoutSize(Container parent) { return sizeFor(parent, true, columns); }

    /** Returns the preferred height for a grid limited to the supplied number of columns. */
    public Dimension preferredLayoutSize(Container parent, int activeColumns) {
        return sizeFor(parent, false, activeColumns);
    }

    private Dimension sizeFor(Container parent, boolean minimum, int columns) {
        synchronized (parent.getTreeLock()) {
            Insets insets = parent.getInsets();
            int count = visibleCount(parent);
            int rows = (count + columns - 1) / columns;
            int cellWidth = 0;
            int cellHeight = 0;
            for (Component child : parent.getComponents()) {
                if (!child.isVisible()) continue;
                Dimension d = minimum ? child.getMinimumSize() : child.getPreferredSize();
                cellWidth = Math.max(cellWidth, d.width);
                cellHeight = Math.max(cellHeight, d.height);
            }
            int width = insets.left + insets.right + columns * cellWidth
                    + Math.max(0, columns - 1) * horizontalGap;
            int height = insets.top + insets.bottom + rows * cellHeight
                    + Math.max(0, rows - 1) * verticalGap;
            return new Dimension(width, height);
        }
    }

    @Override public void layoutContainer(Container parent) {
        layoutContainer(parent, columns);
    }

    /** Lays out the grid using the column count selected by its container. */
    public void layoutContainer(Container parent, int columns) {
        synchronized (parent.getTreeLock()) {
            Insets insets = parent.getInsets();
            int availableWidth = Math.max(0, parent.getWidth() - insets.left - insets.right);
            int availableHeight = Math.max(0, parent.getHeight() - insets.top - insets.bottom);
            int count = visibleCount(parent);
            int rows = Math.max(1, (count + columns - 1) / columns);
            int cellWidth = Math.max(0, (availableWidth - Math.max(0, columns - 1) * horizontalGap) / columns);
            int cellHeight = rows == 0 ? 0
                    : Math.max(0, (availableHeight - Math.max(0, rows - 1) * verticalGap) / rows);
            boolean leftToRight = parent.getComponentOrientation().isLeftToRight();
            int cell = 0;
            for (Component child : parent.getComponents()) {
                if (!child.isVisible()) continue;
                int row = cell / columns;
                int col = cell % columns;
                if (!leftToRight) col = columns - col - 1;
                int x = insets.left + col * (cellWidth + horizontalGap);
                int y = insets.top + row * (cellHeight + verticalGap);
                int width = col == columns - 1 ? Math.max(0, parent.getWidth() - insets.right - x) : cellWidth;
                int height = row == rows - 1 ? Math.max(0, parent.getHeight() - insets.bottom - y) : cellHeight;
                child.setBounds(x, y, width, height);
                cell++;
            }
        }
    }

    private int visibleCount(Container parent) {
        int count = 0;
        for (Component child : parent.getComponents()) if (child.isVisible()) count++;
        return count;
    }
}
