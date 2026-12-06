package org.swingcss.ui.containers;

import java.awt.*;

/**
 * Concrete convenience panel with rounded corners.
 *
 * @see org.swingcss.core.BordererJPanel
 */
public class BordererJPanel extends org.swingcss.core.BordererJPanel {

    /** Creates a panel with a small translucent outline. */
    public BordererJPanel() {
        super(10, new Color(0,0,0,1),1);
    }

    /**
     * Creates a panel with the requested radius and outline width.
     *
     * @param borderRadius corner arc diameter in pixels
     * @param borderWidth outline thickness in pixels
     */
    public BordererJPanel(int borderRadius, int borderWidth) {
        super(borderRadius,null,borderWidth);
    }
}
