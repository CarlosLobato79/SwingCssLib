package org.swingcss.ui.controls;

import org.swingcss.style.ComponentStyle;

import javax.swing.Icon;
import javax.swing.plaf.basic.BasicCheckBoxUI;

/** Swing UI delegate that changes only the checkbox indicator appearance. */
final class CssCheckBoxUI extends BasicCheckBoxUI {
    private final Icon indicator;

    CssCheckBoxUI(ComponentStyle style) { indicator = new CssIndicatorIcon(style, false); }

    @Override public Icon getDefaultIcon() { return indicator; }
}
