package org.swingcss.ui.controls;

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

    public CssScrollPane() { this(null); }
    public CssScrollPane(Component view) {
        super(view);
        setBorder(new EmptyBorder(0, 0, 0, 0));
        setOpaque(false);
        JViewport viewport = getViewport();
        viewport.setOpaque(false);
        setVerticalScrollBar(new CssScrollBar(CssScrollBar.VERTICAL));
        setHorizontalScrollBar(new CssScrollBar(CssScrollBar.HORIZONTAL));
        applyBarColors();
    }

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
