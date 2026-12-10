package org.swingcss.ui.controls;

import org.swingcss.style.ComponentStyle;

import javax.swing.JTabbedPane;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.RenderingHints;
import java.util.Objects;

/** JTabbedPane with padded tabs and SwingCSS selection, surface, and border colors. */
public class CssTabbedPane extends JTabbedPane {
    private ComponentStyle componentStyle;

    @Override public void updateUI() {
        setUI(new BasicTabbedPaneUI() {
            @Override protected void installDefaults() {
                super.installDefaults();
                ComponentStyle style = style();
                Insets padding = style.getPadding();
                tabInsets = new Insets(padding.top, padding.left, padding.bottom, padding.right);
                selectedTabPadInsets = new Insets(0, 0, 0, 0);
                contentBorderInsets = new Insets(1, 1, 1, 1);
            }

            @Override protected void paintTabBackground(Graphics graphics, int placement, int tabIndex,
                    int x, int y, int width, int height, boolean selected) {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                ComponentStyle style = style();
                Color background = selected
                        ? (style.getFocusBorderColor() == null ? style.getBorderColor() : style.getFocusBorderColor())
                        : style.getBackground();
                if (background != null) {
                    g.setColor(background);
                    int radius = style.getBorderRadius() * 2;
                    g.fillRoundRect(x, y, width, height + 3, radius, radius);
                }
                g.dispose();
            }

            @Override protected void paintTabBorder(Graphics graphics, int placement, int tabIndex,
                    int x, int y, int width, int height, boolean selected) {
                ComponentStyle style = style();
                if (selected || style.getBorderColor() == null) return;
                graphics.setColor(style.getBorderColor());
                graphics.drawLine(x, y + height, x + width, y + height);
            }

            @Override protected void paintText(Graphics graphics, int placement, Font font, FontMetrics metrics,
                    int tabIndex, String title, java.awt.Rectangle textBounds, boolean selected) {
                graphics.setFont(font);
                graphics.setColor(selected ? Color.WHITE : style().getForeground());
                graphics.drawString(title, textBounds.x, textBounds.y + metrics.getAscent());
            }

            @Override protected void paintContentBorder(Graphics graphics, int placement, int selectedIndex) {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int x = 0, y = 0, width = tabPane.getWidth(), height = tabPane.getHeight();
                int tabAreaHeight = tabAreaInsets.top + runCount * maxTabHeight + tabAreaInsets.bottom;
                int tabAreaWidth = tabAreaInsets.left + runCount * maxTabWidth + tabAreaInsets.right;
                switch (placement) {
                    case TOP: y = tabAreaHeight; height -= y; break;
                    case BOTTOM: height -= tabAreaHeight; break;
                    case LEFT: x = tabAreaWidth; width -= x; break;
                    case RIGHT: width -= tabAreaWidth; break;
                    default: break;
                }
                ComponentStyle style = style();
                if (style.getBackground() != null) {
                    g.setColor(style.getBackground());
                    g.fillRect(x, y, Math.max(0, width), Math.max(0, height));
                }
                if (style.getBorderWidth() > 0 && style.getBorderColor() != null) {
                    g.setColor(style.getBorderColor());
                    g.drawRect(x, y, Math.max(0, width - 1), Math.max(0, height - 1));
                }
                g.dispose();
            }

            private ComponentStyle style() {
                return componentStyle == null ? ComponentStyle.builder().build() : componentStyle;
            }
        });
    }

    public CssTabbedPane() { this(TOP, ComponentStyle.builder().build()); }
    public CssTabbedPane(int tabPlacement) { this(tabPlacement, ComponentStyle.builder().build()); }
    public CssTabbedPane(ComponentStyle style) { this(TOP, style); }
    public CssTabbedPane(int tabPlacement, ComponentStyle style) {
        super(tabPlacement);
        setStyle(style);
    }

    public final void setStyle(ComponentStyle style) {
        componentStyle = Objects.requireNonNull(style, "style");
        setBackground(style.getBackground());
        setForeground(style.getForeground());
        updateUI();
        repaint();
    }

    public ComponentStyle getStyle() { return componentStyle; }
}
