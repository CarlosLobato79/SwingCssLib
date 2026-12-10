package org.swingcss.ui.controls;

import org.swingcss.style.ComponentStyle;

import javax.swing.JComponent;
import javax.swing.JSlider;
import javax.swing.plaf.basic.BasicSliderUI;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** JSlider with a rounded track, colored value segment, and circular thumb. */
public class CssSlider extends JSlider {
    private ComponentStyle componentStyle = ComponentStyle.builder().build();
    private Color trackColor = new Color(224, 229, 233);
    private Color valueColor = new Color(0, 165, 104);
    private Color thumbColor = Color.WHITE;

    @Override public void updateUI() {
        setUI(new BasicSliderUI(this) {
            @Override public void paintFocus(Graphics graphics) { }

            @Override protected java.awt.Dimension getThumbSize() {
                return new java.awt.Dimension(18, 18);
            }

            @Override public void paintTrack(Graphics graphics) {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (slider.getOrientation() == HORIZONTAL) {
                    int y = trackRect.y + (trackRect.height - 6) / 2;
                    int center = thumbRect.x + thumbRect.width / 2;
                    g.setColor(trackColor);
                    g.fillRoundRect(trackRect.x, y, trackRect.width, 6, 6, 6);
                    g.setColor(valueColor);
                    if (slider.getComponentOrientation().isLeftToRight()) {
                        g.fillRoundRect(trackRect.x, y, Math.max(0, center - trackRect.x), 6, 6, 6);
                    } else {
                        int end = trackRect.x + trackRect.width;
                        g.fillRoundRect(center, y, Math.max(0, end - center), 6, 6, 6);
                    }
                } else {
                    int x = trackRect.x + (trackRect.width - 6) / 2;
                    int center = thumbRect.y + thumbRect.height / 2;
                    g.setColor(trackColor);
                    g.fillRoundRect(x, trackRect.y, 6, trackRect.height, 6, 6);
                    g.setColor(valueColor);
                    g.fillRoundRect(x, center, 6, Math.max(0, trackRect.y + trackRect.height - center), 6, 6);
                }
                g.dispose();
            }

            @Override public void paintThumb(Graphics graphics) {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(thumbColor);
                g.fillOval(thumbRect.x, thumbRect.y, thumbRect.width, thumbRect.height);
                g.setColor(valueColor);
                g.drawOval(thumbRect.x, thumbRect.y, thumbRect.width - 1, thumbRect.height - 1);
                g.dispose();
            }
        });
    }

    public CssSlider() { this(HORIZONTAL, ComponentStyle.builder().build()); }
    public CssSlider(int orientation) { this(orientation, ComponentStyle.builder().build()); }
    public CssSlider(int min, int max, int value) { this(HORIZONTAL, ComponentStyle.builder().build()); setMinimum(min); setMaximum(max); setValue(value); }
    public CssSlider(int orientation, ComponentStyle style) {
        super(orientation);
        setOpaque(false);
        setStyle(style);
    }

    public void setStyle(ComponentStyle style) {
        if (style == null) throw new NullPointerException("style");
        componentStyle = style;
        if (style.getBorderColor() != null) trackColor = style.getBorderColor();
        if (style.getFocusBorderColor() != null) valueColor = style.getFocusBorderColor();
        repaint();
    }

    public ComponentStyle getStyle() { return componentStyle; }
    public void setSliderColors(Color track, Color value, Color thumb) {
        if (track == null || value == null || thumb == null) throw new NullPointerException("slider colors");
        trackColor = track;
        valueColor = value;
        thumbColor = thumb;
        repaint();
    }
}
