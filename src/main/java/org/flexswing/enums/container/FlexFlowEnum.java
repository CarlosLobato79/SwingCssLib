package org.flexswing.enums.container;

/**
 * Enum que define las combinaciones posibles para la propiedad `flex-flow` en un contenedor Flexbox.
 */
public enum FlexFlowEnum {
    /**
     * Dirección horizontal (de izquierda a derecha) sin envoltura.
     */
    ROW_NOWRAP,

    /**
     * Dirección horizontal (de izquierda a derecha) con envoltura.
     */
    ROW_WRAP,

    /**
     * Dirección horizontal (de izquierda a derecha) con envoltura inversa.
     */
    ROW_WRAP_REVERSE,

    /**
     * Dirección horizontal inversa (de derecha a izquierda) sin envoltura.
     */
    ROW_REVERSE_NOWRAP,

    /**
     * Dirección horizontal inversa (de derecha a izquierda) con envoltura.
     */
    ROW_REVERSE_WRAP,

    /**
     * Dirección horizontal inversa (de derecha a izquierda) con envoltura inversa.
     */
    ROW_REVERSE_WRAP_REVERSE,

    /**
     * Dirección vertical (de arriba hacia abajo) sin envoltura.
     */
    COLUMN_NOWRAP,

    /**
     * Dirección vertical (de arriba hacia abajo) con envoltura.
     */
    COLUMN_WRAP,

    /**
     * Dirección vertical (de arriba hacia abajo) con envoltura inversa.
     */
    COLUMN_WRAP_REVERSE,

    /**
     * Dirección vertical inversa (de abajo hacia arriba) sin envoltura.
     */
    COLUMN_REVERSE_NOWRAP,

    /**
     * Dirección vertical inversa (de abajo hacia arriba) con envoltura.
     */
    COLUMN_REVERSE_WRAP,

    /**
     * Dirección vertical inversa (de abajo hacia arriba) con envoltura inversa.
     */
    COLUMN_REVERSE_WRAP_REVERSE
}
