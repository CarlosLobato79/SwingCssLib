package org.swingcss.ui.controls;

import org.swingcss.style.ComponentStyle;

import javax.swing.JComponent;
import javax.swing.JProgressBar;
import javax.swing.BorderFactory;
import javax.swing.plaf.basic.BasicProgressBarUI;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;

/** Progress bar with rounded SwingCSS track/fill and determinate or animated states. */
public class CssProgressBar extends JProgressBar {
    private ComponentStyle componentStyle = ComponentStyle.builder().build();
    private Color trackColor = new Color(230, 234, 237);
    private Color progressColor = new Color(0, 165, 104);

    @Override public void updateUI() {
        setUI(new BasicProgressBarUI() {
            @Override protected void paintDeterminate(Graphics graphics, JComponent component) {
                paintTrackAndFill(graphics, false);
            }
            @Override protected void paintIndeterminate(Graphics graphics, JComponent component) {
                paintTrackAndFill(graphics, true);
            }
            private void paintTrackAndFill(Graphics graphics, boolean indeterminate) {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int width = getWidth();
                int height = getHeight();
                int arc = componentStyle.getBorderRadius() * 2;
                g.setColor(trackColor);
                g.fillRoundRect(0, 0, width, height, arc, arc);
                g.setColor(progressColor);
                if (indeterminate) {
                    int segment = Math.max(20, (progressBar.getOrientation() == HORIZONTAL ? width : height) / 4);
                    int travel = (progressBar.getOrientation() == HORIZONTAL ? width : height) + segment;
                    int offset = (getAnimationIndex() % 20) * travel / 20 - segment;
                    if (progressBar.getOrientation() == HORIZONTAL) {
                        g.clipRect(0, 0, width, height);
                        g.fillRoundRect(offset, 0, segment, height, arc, arc);
                    } else {
                        g.clipRect(0, 0, width, height);
                        g.fillRoundRect(0, height - offset - segment, width, segment, arc, arc);
                    }
                } else {
                    Insets insets = progressBar.getInsets();
                    int amount = getAmountFull(insets, width, height);
                    if (progressBar.getOrientation() == HORIZONTAL) {
                        int x = progressBar.getComponentOrientation().isLeftToRight()
                                ? insets.left : width - insets.right - amount;
                        g.fillRoundRect(x, insets.top, amount, height - insets.top - insets.bottom, arc, arc);
                    } else {
                        g.fillRoundRect(insets.left, height - insets.bottom - amount,
                                width - insets.left - insets.right, amount, arc, arc);
                    }
                }
                g.dispose();
                if (progressBar.isStringPainted()) {
                    Insets insets = progressBar.getInsets();
                    paintString(graphics, insets.left, insets.top,
                            width - insets.left - insets.right, height - insets.top - insets.bottom, 0, insets);
                }
            }
        });
    }

    public CssProgressBar() { this(HORIZONTAL, ComponentStyle.builder().build()); }
    public CssProgressBar(int orientation) { this(orientation, ComponentStyle.builder().build()); }
    public CssProgressBar(int orientation, ComponentStyle style) {
        super(orientation);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder());
        setStyle(style);
    }

    public void setStyle(ComponentStyle style) {
        if (style == null) throw new NullPointerException("style");
        componentStyle = style;
        if (style.getBackground() != null) trackColor = style.getBackground();
        if (style.getFocusBorderColor() != null) progressColor = style.getFocusBorderColor();
        setForeground(progressColor);
        repaint();
    }

    public ComponentStyle getStyle() { return componentStyle; }
    public void setProgressColors(Color track, Color progress) {
        if (track == null || progress == null) throw new NullPointerException("progress colors");
        trackColor = track;
        progressColor = progress;
        setForeground(progress);
        repaint();
    }
}
