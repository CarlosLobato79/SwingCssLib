package org.swingcss.ui.controls;

import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.style.ComponentStyle;

import javax.swing.JRadioButton;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Insets;
import java.util.Objects;

/** JRadioButton with a SwingCSS-drawn indicator and configurable spacing/colors. */
public class CssRadioButton extends JRadioButton {
    private ComponentStyle componentStyle;

    @Override public void updateUI() {
        ComponentStyle style = componentStyle == null ? ComponentStyle.builder().build() : componentStyle;
        setUI(new CssRadioButtonUI(style));
    }

    public CssRadioButton(String text) { this(text, ComponentStyle.builder().build()); }
    public CssRadioButton(String text, ComponentStyle style) {
        super(text);
        setOpaque(false);
        setIconTextGap(8);
        setStyle(style);
    }

    public final void setStyle(ComponentStyle style) {
        componentStyle = Objects.requireNonNull(style, "style");
        updateUI();
        Insets p = style.getPadding();
        setBorder(new EmptyBorder(p.top, p.left, p.bottom, p.right));
        super.setBackground(style.getBackground());
        super.setForeground(style.getForeground());
        repaint();
        revalidate();
    }

    public ComponentStyle getStyle() { return componentStyle; }
    public void setPadding(PaddingConfig padding) { setStyle(componentStyle.toBuilder().padding(padding).build()); }

    @Override public Color getForeground() {
        return componentStyle == null ? super.getForeground()
                : componentStyle.foregroundFor(isEnabled(), getModel().isRollover());
    }
}
