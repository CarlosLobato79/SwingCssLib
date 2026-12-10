package org.swingcss.interfaces;

/**
 * Representa una propiedad CSS basada en enum.
 * Todos los enums de propiedades deberían implementar esta interfaz.
 */
public interface CssEnumProperty {
    /**
     * Devuelve el valor representado como string en sintaxis CSS.
     * Ej: "row", "center", "bold"
     */
    String getCssValue();
}