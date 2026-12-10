package org.swingcss.layout.flexbox;

import org.junit.Test;
import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.config.flexbox.FlexItem;
import org.swingcss.properties.flexbox.AlignItems;
import org.swingcss.properties.flexbox.AlignContent;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexFlow;
import org.swingcss.properties.flexbox.JustifyContent;
import org.swingcss.ui.containers.FlexJPanel;
import org.swingcss.ui.containers.CssGridPanel;
import org.swingcss.ui.controls.CssScrollPane;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Dimension;

import static org.junit.Assert.*;

public class FlexLayoutTest {
    @Test public void gridDropsColumnsAndGainsVerticalScrollAtNarrowWidth() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            CssGridPanel grid = new CssGridPanel(4, 100, 10, 10);
            for (int i = 0; i < 8; i++) grid.add(child(100, 30));
            CssScrollPane scroll = CssScrollPane.vertical(grid);
            scroll.setSize(500, 75);
            scroll.doLayout();
            scroll.getViewport().doLayout();
            grid.doLayout();
            assertEquals(70, grid.getHeight());
            assertFalse(scroll.getVerticalScrollBar().isVisible());
            assertEquals(0, grid.getComponent(3).getY());
            scroll.setSize(245, 75);
            scroll.doLayout();
            scroll.getViewport().doLayout();
            grid.doLayout();
            assertEquals(150, grid.getHeight());
            assertTrue(scroll.getVerticalScrollBar().isVisible());
            assertEquals(40, grid.getComponent(2).getY());
        });
    }
    @Test public void wrapsVisibleItemsAndReflowsWhenTheWidthChanges() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            FlexJPanel row = new FlexJPanel(new FlexConfig.Builder().setFlow(FlexFlow.ROW_WRAP)
                    .setGap(10).setAlignContent(AlignContent.BETWEEN).build());
            JPanel first = child(40, 20);
            JPanel second = child(40, 20);
            JPanel third = child(40, 20);
            row.add(first);
            row.add(second);
            row.add(third);
            row.setSize(100, 80);
            row.doLayout();
            assertEquals(50, second.getX());
            assertEquals(60, third.getY());
            row.setSize(150, 80);
            row.doLayout();
            assertEquals(100, third.getX());
            assertEquals(0, third.getY());
            second.setVisible(false);
            row.setSize(100, 80);
            row.doLayout();
            assertEquals(50, third.getX());
        });
    }

    @Test public void wrapsAReverseColumnAndDistributesGrowthWithinEachLine() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            FlexJPanel column = new FlexJPanel(new FlexConfig.Builder()
                    .setFlow(FlexFlow.COLUMN_REVERSE_WRAP_REVERSE).setGap(5).build());
            JPanel first = child(20, 20);
            JPanel second = child(20, 20);
            JPanel third = child(20, 20);
            column.add(first, FlexItem.sized(25, 1, 0, 25, 40));
            column.add(second, FlexItem.fixed(25));
            column.add(third, FlexItem.fixed(25));
            column.setSize(90, 65);
            column.doLayout();
            assertEquals(70, first.getX());
            assertEquals(35, first.getHeight());
            assertEquals(30, first.getY());
            assertEquals(0, second.getY());
            assertEquals(45, third.getX());
            assertEquals(40, third.getY());
        });
    }
    @Test public void fillKeepsFixedSiblingsAndRecalculatesOnResize() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            FlexJPanel row = new FlexJPanel(new FlexConfig.Builder().setGap(10).build());
            JPanel left = child(20, 20);
            JPanel middle = child(500, 20);
            JPanel right = child(40, 20);
            row.add(left);
            row.add(middle, FlexItem.fill());
            row.add(right);
            row.setSize(300, 50);
            row.doLayout();
            assertEquals(220, middle.getWidth());
            assertEquals(260, right.getX());
            row.setSize(160, 50);
            row.doLayout();
            assertEquals(80, middle.getWidth());
            assertEquals(120, right.getX());
        });
    }

    @Test public void distributesAgainWhenAnItemHitsItsLimit() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            FlexJPanel row = new FlexJPanel(new FlexConfig.Builder().build());
            JPanel first = child(10, 20);
            JPanel second = child(10, 20);
            row.add(first, FlexItem.sized(50, 1, 1, 40, 60));
            row.add(second, FlexItem.sized(50, 1, 1, 10, 500));
            row.setSize(200, 25);
            row.doLayout();
            assertEquals(60, first.getWidth());
            assertEquals(140, second.getWidth());
            row.setSize(60, 25);
            row.doLayout();
            assertEquals(40, first.getWidth());
            assertEquals(20, second.getWidth());
        });
    }

    @Test public void ordinaryChildrenKeepTheirSizeAndJustification() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            FlexJPanel row = new FlexJPanel(new FlexConfig.Builder()
                    .setJustifyContent(JustifyContent.SPACE_BETWEEN).build());
            JPanel first = child(30, 20);
            JPanel second = child(20, 20);
            row.add(first);
            row.add(second);
            row.setSize(100, 50);
            row.doLayout();
            assertEquals(30, first.getWidth());
            assertEquals(80, second.getX());
        });
    }

    @Test public void verticalViewportFitsWidthAndAllowsScrollingToLastRow() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            FlexConfig column = new FlexConfig.Builder().setFlexDirection(FlexDirection.COLUMN)
                    .setAlignItems(AlignItems.STRETCH).build();
            FlexJPanel rows = new FlexJPanel(column);
            for (int i = 0; i < 10; i++) rows.add(child(500, 25));
            CssScrollPane scroll = CssScrollPane.vertical(rows);
            FlexJPanel parent = new FlexJPanel(column);
            parent.add(child(20, 30));
            parent.add(scroll, FlexItem.fill());
            parent.setSize(200, 130);
            parent.doLayout();
            scroll.doLayout();
            scroll.getViewport().doLayout();
            rows.doLayout();
            assertEquals(100, scroll.getHeight());
            assertEquals(scroll.getViewport().getExtentSize().width, rows.getWidth());
            assertEquals(0, scroll.getViewport().getViewPosition().y);
            assertEquals(25, rows.getComponent(0).getHeight());
            assertEquals(225, rows.getComponent(9).getY());
            assertTrue(scroll.getVerticalScrollBar().isVisible());
            scroll.getVerticalScrollBar().setValue(Integer.MAX_VALUE);
            assertEquals(rows.getHeight(), scroll.getViewport().getViewRect().y
                    + scroll.getViewport().getExtentSize().height);
        });
    }

    private static JPanel child(int width, int height) {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(width, height));
        return panel;
    }
}
