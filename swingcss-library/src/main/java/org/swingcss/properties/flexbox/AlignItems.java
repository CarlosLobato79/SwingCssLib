package org.swingcss.properties.flexbox;

import org.swingcss.interfaces.CssEnumProperty;

/**
 * Enum que define las opciones de alineación de los elementos dentro de un contenedor Flexbox.
 * Utilizado para especificar cómo se alinean los elementos a lo largo del eje transversal en un contenedor Flexbox.
 */
public enum AlignItems implements CssEnumProperty {

    FLEX_START("flex-start"),
    FLEX_END("flex-end"),
    CENTER("center"),
    STRETCH("stretch"),
    BASELINE("baseline");

    private final String cssValue;

    AlignItems(String cssValue) {
        this.cssValue = cssValue;
    }

    @Override
    public String getCssValue() {
        return cssValue;
    }

    @Override
    public String toString() {
        return cssValue;
    }
}
