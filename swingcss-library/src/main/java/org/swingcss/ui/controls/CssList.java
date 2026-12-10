package org.swingcss.ui.controls;

import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.style.ComponentStyle;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import javax.swing.JLabel;
import javax.swing.ListCellRenderer;
import javax.swing.ListModel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Component;
import java.awt.Insets;
import java.util.Objects;

/** JList whose items use SwingCSS padding, colors, and selection styling. */
public class CssList<E> extends JList<E> {
    private ComponentStyle componentStyle;

    public CssList() { this(ComponentStyle.builder().build()); }
    public CssList(E[] values) { super(values); initialize(ComponentStyle.builder().build()); }
    public CssList(ListModel<E> model) { super(model); initialize(ComponentStyle.builder().build()); }
    public CssList(ComponentStyle style) { initialize(style); }
    public CssList(E[] values, ComponentStyle style) { super(values); initialize(style); }
    public CssList(ListModel<E> model, ComponentStyle style) { super(model); initialize(style); }

    private void initialize(ComponentStyle style) {
        setOpaque(false);
        setCellRenderer(new SwingCssRenderer());
        setStyle(style);
    }

    public final void setStyle(ComponentStyle style) {
        componentStyle = Objects.requireNonNull(style, "style");
        setBackground(style.getBackground());
        setForeground(style.getForeground());
        setSelectionBackground(style.getFocusBorderColor() == null ? style.getBorderColor() : style.getFocusBorderColor());
        setSelectionForeground(Color.WHITE);
        setCellRenderer(new SwingCssRenderer());
        repaint();
    }

    public ComponentStyle getStyle() { return componentStyle; }
    public void setPadding(PaddingConfig padding) { setStyle(componentStyle.toBuilder().padding(padding).build()); }

    private final class SwingCssRenderer extends DefaultListCellRenderer implements ListCellRenderer<Object> {
        @Override public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                               boolean selected, boolean focused) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, selected, focused);
            Insets p = componentStyle.getPadding();
            label.setBorder(new EmptyBorder(Math.max(3, p.top / 2), p.left,
                    Math.max(3, p.bottom / 2), p.right));
            label.setFont(CssList.this.getFont());
            label.setOpaque(true);
            label.setBackground(selected ? CssList.this.getSelectionBackground() : componentStyle.getBackground());
            label.setForeground(selected ? CssList.this.getSelectionForeground()
                    : componentStyle.foregroundFor(CssList.this.isEnabled(), false));
            return label;
        }
    }
}
