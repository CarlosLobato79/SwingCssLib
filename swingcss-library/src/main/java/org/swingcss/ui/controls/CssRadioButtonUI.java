package org.swingcss.ui.controls;

import org.swingcss.style.ComponentStyle;

import javax.swing.Icon;
import javax.swing.plaf.basic.BasicRadioButtonUI;

/** Swing UI delegate that changes only the radio indicator appearance. */
final class CssRadioButtonUI extends BasicRadioButtonUI {
    private final Icon indicator;

    CssRadioButtonUI(ComponentStyle style) { indicator = new CssIndicatorIcon(style, true); }

    @Override public Icon getDefaultIcon() { return indicator; }
}
