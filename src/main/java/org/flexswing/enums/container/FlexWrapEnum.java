package org.flexswing.enums.container;

/**
 * Enum que define las opciones disponibles para la propiedad `flex-wrap` en un contenedor Flexbox.
 */
public enum FlexWrapEnum {
    /**
     * Los ítems no se envuelven, se colocan en una sola línea.
     */
    NOWRAP,

    /**
     * Los ítems se envuelven en múltiples líneas si es necesario.
     */
    WRAP,

    /**
     * Los ítems se envuelven en múltiples líneas en sentido inverso (de abajo hacia arriba).
     */
    WRAP_REVERSE
}
