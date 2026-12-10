package org.swingcss.ui.controls;

import org.swingcss.ui.containers.FlexJPanel;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Component;
import java.util.Objects;

/** JScrollPane configured with SwingCSS scrollbars and a clean viewport surface. */
public class CssScrollPane extends JScrollPane {
    private Color trackColor = new Color(0, 0, 0, 0);
    private Color thumbColor = new Color(145, 153, 160);
    private Color hoverThumbColor = new Color(96, 107, 116);
    private final SmoothScrollController smoothScrollController;
    private boolean smoothScrolling = true;

    public CssScrollPane() { this(null); }

    /** Keeps the panel as wide as the viewport and scrolls overflowing content vertically. */
    public static CssScrollPane vertical(FlexJPanel view) {
        return vertical(view, false);
    }

    /** Keeps the panel at least as tall as the viewport and scrolls overflow vertically. */
    public static CssScrollPane vertical(FlexJPanel view, boolean fillViewportHeight) {
        Objects.requireNonNull(view, "view").setTracksViewportWidth(true);
        view.setTracksViewportHeight(fillViewportHeight);
        CssScrollPane scroll = new CssScrollPane(view);
        scroll.setHorizontalScrollBarPolicy(HORIZONTAL_SCROLLBAR_NEVER);
        return scroll;
    }

    public CssScrollPane(Component view) {
        super(view);
        setBorder(new EmptyBorder(0, 0, 0, 0));
        setOpaque(false);
        JViewport viewport = getViewport();
        viewport.setOpaque(false);
        setVerticalScrollBar(new CssScrollBar(CssScrollBar.VERTICAL));
        setHorizontalScrollBar(new CssScrollBar(CssScrollBar.HORIZONTAL));
        getVerticalScrollBar().setUnitIncrement(20);
        getHorizontalScrollBar().setUnitIncrement(20);
        smoothScrollController = new SmoothScrollController(this);
        addMouseWheelListener(smoothScrollController);
        setWheelScrollingEnabled(false);
        applyBarColors();
    }

    /** Enables or disables animated wheel scrolling. It is enabled by default. */
    public void setSmoothScrolling(boolean enabled) {
        if (smoothScrolling == enabled) return;
        smoothScrolling = enabled;
        smoothScrollController.setEnabled(enabled);
        setWheelScrollingEnabled(!enabled);
    }

    public boolean isSmoothScrolling() { return smoothScrolling; }

    /** Configures normal and hover thumb colors and the optional track. */
    public void setScrollBarColors(Color track, Color thumb, Color hoverThumb) {
        trackColor = track;
        thumbColor = Objects.requireNonNull(thumb, "thumb color");
        hoverThumbColor = hoverThumb;
        applyBarColors();
    }

    private void applyBarColors() {
        apply(getVerticalScrollBar());
        apply(getHorizontalScrollBar());
    }

    private void apply(javax.swing.JScrollBar bar) {
        if (bar instanceof CssScrollBar) {
            CssScrollBar cssBar = (CssScrollBar) bar;
            cssBar.setTrackColor(trackColor);
            cssBar.setThumbColors(thumbColor, hoverThumbColor);
        }
    }
}
