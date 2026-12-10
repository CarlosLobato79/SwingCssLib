package org.swingcss.ui.controls;

import org.swingcss.style.ComponentStyle;

import java.awt.Color;

/**
 * Backward-compatible button name. New code should use {@link CssButton} and
 * configure it with {@link ComponentStyle}.
 *
 * @deprecated Use {@link CssButton}.
 */
@Deprecated
public class BordererButton extends CssButton {
    public BordererButton(String text) {
        super(text, ComponentStyle.builder()
                .border(Color.BLACK, 0)
                .borderRadius(0)
                .build());
    }

    public BordererButton(String text, int borderRadius, Color borderColor, int borderWidth) {
        super(text, ComponentStyle.builder()
                .border(borderColor, borderWidth)
                .borderRadius(borderRadius)
                .build());
    }

    public BordererButton(String text, int borderRadius, Color borderColor, int borderWidth,
                          Color buttonColor, Color hoverColor, Color textColor, Color hoverTextColor) {
        this(text, borderRadius, borderColor, borderWidth);
        setHover(buttonColor, hoverColor, textColor, hoverTextColor);
    }

    public void setHover(Color buttonColor, Color buttonColorHover,
                         Color textColor, Color textHoverColor) {
        setStyle(getStyle().toBuilder()
                .background(buttonColor)
                .foreground(textColor)
                .hover(buttonColorHover, textHoverColor)
                .build());
    }

    public void setCustomBorder(int borderRadius, Color borderColor, int borderWidth) {
        setStyle(getStyle().toBuilder()
                .border(borderColor, borderWidth)
                .borderRadius(borderRadius)
                .build());
    }

    public void setBorderColor(Color borderColor) {
        setStyle(getStyle().toBuilder().border(borderColor, getStyle().getBorderWidth()).build());
    }

    public void setBorderWidth(int borderWidth) {
        setStyle(getStyle().toBuilder().border(getStyle().getBorderColor(), borderWidth).build());
    }
}
