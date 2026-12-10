package org.swingcss.ui.controls;

import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.core.painting.RoundedComponentPainter;
import org.swingcss.style.ComponentStyle;

import javax.swing.ComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JLabel;
import javax.swing.ListCellRenderer;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboBoxRenderer;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Component;
import java.util.Objects;

/** JComboBox with SwingCSS padding, rounded outline, and shared control colors. */
public class CssComboBox<E> extends JComboBox<E> {
    private ComponentStyle componentStyle;

    @Override
    public void updateUI() {
        setUI(new BasicComboBoxUI() {
            @Override
            public void paintCurrentValueBackground(Graphics graphics, java.awt.Rectangle bounds,
                                                    boolean hasFocus) {
                // SwingCSS paints the rounded background and focus outline.
            }

            @Override
            protected JButton createArrowButton() {
                JButton arrow = new JButton("▾");
                arrow.setFont(new java.awt.Font("SansSerif", java.awt.Font.PLAIN, 12));
                arrow.setForeground(CssComboBox.this.getForeground());
                arrow.setFocusable(false);
                arrow.setFocusPainted(false);
                arrow.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 4, 0, 4));
                arrow.setContentAreaFilled(false);
                arrow.setOpaque(false);
                arrow.setPreferredSize(new Dimension(28, 20));
                return arrow;
            }
        });
    }

    public CssComboBox() { this(ComponentStyle.builder().build()); }
    public CssComboBox(E[] items) { super(items); initialize(ComponentStyle.builder().build()); }
    public CssComboBox(ComboBoxModel<E> model) { super(model); initialize(ComponentStyle.builder().build()); }
    public CssComboBox(ComponentStyle style) { initialize(style); }
    public CssComboBox(E[] items, ComponentStyle style) { super(items); initialize(style); }
    public CssComboBox(ComboBoxModel<E> model, ComponentStyle style) { super(model); initialize(style); }

    private void initialize(ComponentStyle style) {
        setOpaque(false);
        setRenderer(new SwingCssRenderer());
        setStyle(style);
    }

    public final void setStyle(ComponentStyle style) {
        this.componentStyle = Objects.requireNonNull(style, "style");
        Insets padding = style.getPadding();
        setBorder(new EmptyBorder(padding.top, padding.left, padding.bottom, padding.right));
        setBackground(style.getBackground());
        setForeground(style.getForeground());
        setRenderer(new SwingCssRenderer());
        for (java.awt.Component child : getComponents()) {
            if (child instanceof JButton) child.setForeground(style.getForeground());
        }
        repaint();
        revalidate();
    }

    public ComponentStyle getStyle() { return componentStyle; }

    /**
     * Renders both the selected value and popup options with the same SwingCSS
     * colors and spacing, instead of the platform look and feel's native list.
     */
    private final class SwingCssRenderer extends BasicComboBoxRenderer implements ListCellRenderer<Object> {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                       boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus);
            ComponentStyle style = componentStyle;
            if (style != null) {
                Insets padding = style.getPadding();
                label.setBorder(new EmptyBorder(Math.max(4, padding.top / 2), padding.left,
                        Math.max(4, padding.bottom / 2), padding.right));
                label.setFont(CssComboBox.this.getFont());
                label.setOpaque(true);
                if (isSelected) {
                    label.setBackground(style.getFocusBorderColor() != null
                            ? style.getFocusBorderColor() : style.getBorderColor());
                    label.setForeground(Color.WHITE);
                } else {
                    label.setBackground(style.getBackground());
                    label.setForeground(style.foregroundFor(CssComboBox.this.isEnabled(), false));
                }
            }
            return label;
        }
    }

    public void setPadding(PaddingConfig padding) {
        setStyle(componentStyle.toBuilder().padding(padding).build());
    }

    public void setBorderRadius(int radius) {
        setStyle(componentStyle.toBuilder().borderRadius(radius).build());
    }

    @Override
    public Color getForeground() {
        if (componentStyle == null) return super.getForeground();
        return componentStyle.foregroundFor(isEnabled(), false);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        RoundedComponentPainter.paintBackground(graphics, this, componentStyle, false, false);
        super.paintComponent(graphics);
    }

    @Override
    protected void paintBorder(Graphics graphics) {
        RoundedComponentPainter.paintBorder(graphics, this, componentStyle, isFocusOwner());
    }
}
