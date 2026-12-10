package org.swingcss.ui.controls;

import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.core.painting.RoundedComponentPainter;
import org.swingcss.style.ComponentStyle;

import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicSpinnerUI;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Insets;
import java.util.Objects;

/** JSpinner with rounded SwingCSS surface and compact custom arrow buttons. */
public class CssSpinner extends JSpinner {
    private ComponentStyle componentStyle;

    @Override public void updateUI() {
        setUI(new BasicSpinnerUI() {
            @Override protected Component createNextButton() { return arrowButton("▲"); }
            @Override protected Component createPreviousButton() { return arrowButton("▼"); }
        });
    }

    public CssSpinner() { this(new SpinnerNumberModel(1, 0, 99, 1), ComponentStyle.builder().build()); }
    public CssSpinner(SpinnerModel model) { this(model, ComponentStyle.builder().build()); }
    public CssSpinner(ComponentStyle style) { this(new SpinnerNumberModel(1, 0, 99, 1), style); }
    public CssSpinner(SpinnerModel model, ComponentStyle style) {
        super(model);
        setOpaque(false);
        setStyle(style);
    }

    private JButton arrowButton(String glyph) {
        JButton button = new JButton(glyph);
        button.setFocusable(false);
        button.setContentAreaFilled(false);
        button.setBorder(new EmptyBorder(0, 6, 0, 6));
        button.setPreferredSize(new Dimension(24, 14));
        button.setFont(button.getFont().deriveFont(8f));
        if (componentStyle != null) button.setForeground(componentStyle.getForeground());
        return button;
    }

    public final void setStyle(ComponentStyle style) {
        componentStyle = Objects.requireNonNull(style, "style");
        Insets p = style.getPadding();
        setBorder(new EmptyBorder(p.top, p.left, p.bottom, p.right));
        setBackground(style.getBackground());
        setForeground(style.getForeground());
        if (getEditor() instanceof DefaultEditor) {
            JFormattedTextField field = ((DefaultEditor) getEditor()).getTextField();
            field.setBorder(new EmptyBorder(0, 2, 0, 2));
            field.setOpaque(false);
            field.setForeground(style.getForeground());
            field.setBackground(style.getBackground());
        }
        for (Component child : getComponents()) {
            if (child instanceof JButton) child.setForeground(style.getForeground());
        }
        repaint();
        revalidate();
    }

    public ComponentStyle getStyle() { return componentStyle; }
    public void setPadding(PaddingConfig padding) { setStyle(componentStyle.toBuilder().padding(padding).build()); }
    public void setBorderRadius(int radius) { setStyle(componentStyle.toBuilder().borderRadius(radius).build()); }

    @Override public Color getForeground() {
        return componentStyle == null ? super.getForeground() : componentStyle.getForeground();
    }

    @Override protected void paintComponent(Graphics graphics) {
        RoundedComponentPainter.paintBackground(graphics, this, componentStyle, false, false);
        super.paintComponent(graphics);
    }
    @Override protected void paintBorder(Graphics graphics) {
        RoundedComponentPainter.paintBorder(graphics, this, componentStyle, isFocusOwner());
    }
}
