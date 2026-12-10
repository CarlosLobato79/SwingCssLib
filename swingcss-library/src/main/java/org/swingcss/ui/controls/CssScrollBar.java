package org.swingcss.ui.controls;

import javax.swing.JButton;
import javax.swing.JScrollBar;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.util.Objects;

/** JScrollBar with a compact track, rounded thumb, and hidden arrow buttons. */
public class CssScrollBar extends JScrollBar {
    private Color trackColor = new Color(0, 0, 0, 0);
    private Color thumbColor = new Color(145, 153, 160);
    private Color hoverThumbColor = new Color(96, 107, 116);

    public CssScrollBar() { this(VERTICAL); }
    public CssScrollBar(int orientation) {
        super(orientation);
        setOpaque(false);
        setPreferredSize(orientation == VERTICAL ? new Dimension(12, 48) : new Dimension(48, 12));
        installCssUI();
    }

    public void setThumbColors(Color normal, Color hover) {
        thumbColor = Objects.requireNonNull(normal, "normal thumb color");
        hoverThumbColor = hover == null ? normal : hover;
        repaint();
    }

    public void setTrackColor(Color color) { trackColor = color; repaint(); }

    private void installCssUI() {
        setUI(new BasicScrollBarUI() {
            @Override protected JButton createDecreaseButton(int orientation) { return zeroButton(); }
            @Override protected JButton createIncreaseButton(int orientation) { return zeroButton(); }
            @Override protected void paintTrack(Graphics g, javax.swing.JComponent c, Rectangle bounds) {
                if (trackColor == null || trackColor.getAlpha() == 0) return;
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(trackColor);
                int radius = Math.min(bounds.width, bounds.height);
                g2.fillRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, radius, radius);
                g2.dispose();
            }
            @Override protected void paintThumb(Graphics g, javax.swing.JComponent c, Rectangle bounds) {
                if (bounds.isEmpty() || !scrollbar.isEnabled()) return;
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isThumbRollover() ? hoverThumbColor : thumbColor);
                g2.fillRoundRect(bounds.x + 2, bounds.y + 2,
                        Math.max(0, bounds.width - 4), Math.max(0, bounds.height - 4), 12, 12);
                g2.dispose();
            }
            @Override protected Dimension getMinimumThumbSize() { return new Dimension(8, 24); }
        });
    }

    private JButton zeroButton() {
        JButton button = new JButton();
        button.setPreferredSize(new Dimension(0, 0));
        button.setMinimumSize(new Dimension(0, 0));
        button.setMaximumSize(new Dimension(0, 0));
        button.setFocusable(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        return button;
    }
}
