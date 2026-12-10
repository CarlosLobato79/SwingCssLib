package org.swingcss.ui.containers;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.layout.grid.CssGridLayout;

import javax.swing.JScrollPane;
import javax.swing.JViewport;
import java.awt.Dimension;
import java.awt.Insets;

/** A grid that drops columns as its vertical viewport becomes narrower. */
public final class CssGridPanel extends FlexJPanel {
    private final CssGridLayout grid;
    private final int minCellWidth;

    public CssGridPanel(int maxColumns, int minCellWidth, int horizontalGap, int verticalGap) {
        super(new FlexConfig.Builder().build());
        if (minCellWidth < 1) throw new IllegalArgumentException("Minimum cell width must be positive");
        this.grid = new CssGridLayout(maxColumns, horizontalGap, verticalGap);
        this.minCellWidth = minCellWidth;
        setLayout(grid);
    }

    @Override public Dimension getPreferredSize() {
        if (isPreferredSizeSet() || grid == null) return super.getPreferredSize();
        return grid.preferredLayoutSize(this, columnsFor(availableWidth()));
    }

    private int availableWidth() {
        int width = getWidth();
        if (getParent() instanceof JViewport && getParent().getParent() instanceof JScrollPane) {
            JScrollPane scroll = (JScrollPane) getParent().getParent();
            if (getScrollableTracksViewportWidth() && scroll.getWidth() > 0) {
                Insets insets = scroll.getInsets();
                width = Math.max(1, scroll.getWidth() - insets.left - insets.right
                        - scroll.getVerticalScrollBar().getPreferredSize().width);
            }
        }
        return width;
    }

    @Override public void doLayout() {
        grid.layoutContainer(this, columnsFor(availableWidth()));
    }

    private int columnsFor(int width) {
        if (width <= 0) return grid.getColumns();
        Insets insets = getInsets();
        int gap = grid.getHorizontalGap();
        long inner = (long) width - insets.left - insets.right;
        return (int) Math.max(1, Math.min(grid.getColumns(), (inner + gap) / ((long) minCellWidth + gap)));
    }
}
