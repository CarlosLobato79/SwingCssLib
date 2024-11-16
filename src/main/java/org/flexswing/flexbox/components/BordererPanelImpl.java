package org.flexswing.flexbox.components;

import java.awt.*;

public class BordererPanelImpl extends BordererPanel {

    public BordererPanelImpl() {
        super(10, new Color(0,0,0,1),1);
    }

    public BordererPanelImpl(int borderRadius,int borderWidth) {
        super(borderRadius,null,borderWidth);
    }
}
