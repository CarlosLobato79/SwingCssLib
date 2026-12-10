package org.swingcss.ui.controls;

import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.style.ComponentStyle;

import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Component;
import java.awt.Insets;
import java.util.Objects;

/** JTable with SwingCSS cell spacing, header styling, grid, and selection colors. */
public class CssTable extends JTable {
    private ComponentStyle componentStyle;
    private Color alternateRowColor = new Color(247, 249, 250);

    public CssTable() { this(ComponentStyle.builder().build()); }
    public CssTable(Object[][] rows, Object[] columns) { super(rows, columns); initialize(ComponentStyle.builder().build()); }
    public CssTable(TableModel model) { super(model); initialize(ComponentStyle.builder().build()); }
    public CssTable(ComponentStyle style) { initialize(style); }
    public CssTable(Object[][] rows, Object[] columns, ComponentStyle style) { super(rows, columns); initialize(style); }
    public CssTable(TableModel model, ComponentStyle style) { super(model); initialize(style); }

    private void initialize(ComponentStyle style) {
        setFillsViewportHeight(true);
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        setRowHeight(32);
        setShowVerticalLines(false);
        setStyle(style);
    }

    public final void setStyle(ComponentStyle style) {
        componentStyle = Objects.requireNonNull(style, "style");
        setBackground(style.getBackground());
        setForeground(style.getForeground());
        setGridColor(new Color(231, 234, 237));
        Color selection = style.getFocusBorderColor() == null ? style.getBorderColor() : style.getFocusBorderColor();
        setSelectionBackground(selection);
        setSelectionForeground(Color.WHITE);
        setDefaultRenderer(Object.class, new SwingCssCellRenderer());
        setDefaultRenderer(Number.class, new SwingCssCellRenderer());
        JTableHeader header = getTableHeader();
        header.setReorderingAllowed(false);
        header.setDefaultRenderer(new SwingCssHeaderRenderer());
        repaint();
    }

    public ComponentStyle getStyle() { return componentStyle; }
    public void setPadding(PaddingConfig padding) { setStyle(componentStyle.toBuilder().padding(padding).build()); }
    public void setAlternateRowColor(Color color) { alternateRowColor = Objects.requireNonNull(color, "color"); repaint(); }

    private final class SwingCssCellRenderer extends DefaultTableCellRenderer {
        @Override public Component getTableCellRendererComponent(JTable table, Object value, boolean selected,
                boolean focused, int row, int column) {
            JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, selected, focused, row, column);
            Insets p = componentStyle.getPadding();
            label.setBorder(new EmptyBorder(Math.max(3, p.top / 2), p.left,
                    Math.max(3, p.bottom / 2), p.right));
            label.setOpaque(true);
            if (selected) {
                label.setBackground(getSelectionBackground());
                label.setForeground(getSelectionForeground());
            } else {
                label.setBackground(row % 2 == 0 ? componentStyle.getBackground() : alternateRowColor);
                label.setForeground(componentStyle.foregroundFor(isEnabled(), false));
            }
            return label;
        }
    }

    private final class SwingCssHeaderRenderer extends DefaultTableCellRenderer {
        @Override public Component getTableCellRendererComponent(JTable table, Object value, boolean selected,
                boolean focused, int row, int column) {
            JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, selected, focused, row, column);
            Insets p = componentStyle.getPadding();
            label.setBorder(new EmptyBorder(Math.max(5, p.top / 2), p.left,
                    Math.max(5, p.bottom / 2), p.right));
            label.setOpaque(true);
            label.setBackground(new Color(245, 247, 248));
            label.setForeground(componentStyle.getForeground());
            label.setFont(table.getFont().deriveFont(java.awt.Font.BOLD));
            return label;
        }
    }
}
