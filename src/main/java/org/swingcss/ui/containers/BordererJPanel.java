package org.swingcss.ui.containers;

import java.awt.*;

public class BordererJPanel extends org.swingcss.core.BordererJPanel {

    public BordererJPanel() {
        super(10, new Color(0,0,0,1),1);
    }

    public BordererJPanel(int borderRadius, int borderWidth) {
        super(borderRadius,null,borderWidth);
    }
}
