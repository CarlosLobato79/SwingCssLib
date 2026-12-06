package org.swingcss.properties.flexbox;

/**
 * Preset combinations of flex direction and wrapping, equivalent to CSS
 * {@code flex-flow} combinations.
 */
public enum FlexFlow {
    /**
     * Dirección horizontal (de izquierda a derecha) sin envoltura.
     */
    ROW_NOWRAP(FlexDirection.ROW, FlexWrap.NOWRAP),

    /**
     * Dirección horizontal (de izquierda a derecha) con envoltura.
     */
    ROW_WRAP(FlexDirection.ROW, FlexWrap.WRAP),

    /**
     * Dirección horizontal (de izquierda a derecha) con envoltura inversa.
     */
    ROW_WRAP_REVERSE(FlexDirection.ROW, FlexWrap.WRAP_REVERSE),

    /**
     * Dirección horizontal inversa (de derecha a izquierda) sin envoltura.
     */
    ROW_REVERSE_NOWRAP(FlexDirection.ROW_REVERSE, FlexWrap.NOWRAP),

    /**
     * Dirección horizontal inversa (de derecha a izquierda) con envoltura.
     */
    ROW_REVERSE_WRAP(FlexDirection.ROW_REVERSE, FlexWrap.WRAP),

    /**
     * Dirección horizontal inversa (de derecha a izquierda) con envoltura inversa.
     */
    ROW_REVERSE_WRAP_REVERSE(FlexDirection.ROW_REVERSE, FlexWrap.WRAP_REVERSE),

    /**
     * Dirección vertical (de arriba hacia abajo) sin envoltura.
     */
    COLUMN_NOWRAP(FlexDirection.COLUMN, FlexWrap.NOWRAP),

    /**
     * Dirección vertical (de arriba hacia abajo) con envoltura.
     */
    COLUMN_WRAP(FlexDirection.COLUMN, FlexWrap.WRAP),

    /**
     * Dirección vertical (de arriba hacia abajo) con envoltura inversa.
     */
    COLUMN_WRAP_REVERSE(FlexDirection.COLUMN, FlexWrap.WRAP_REVERSE),

    /**
     * Dirección vertical inversa (de abajo hacia arriba) sin envoltura.
     */
    COLUMN_REVERSE_NOWRAP(FlexDirection.COLUMN_REVERSE, FlexWrap.NOWRAP),

    /**
     * Dirección vertical inversa (de abajo hacia arriba) con envoltura.
     */
    COLUMN_REVERSE_WRAP(FlexDirection.COLUMN_REVERSE, FlexWrap.WRAP),

    /**
     * Dirección vertical inversa (de abajo hacia arriba) con envoltura inversa.
     */
    COLUMN_REVERSE_WRAP_REVERSE(FlexDirection.COLUMN_REVERSE, FlexWrap.WRAP_REVERSE);

    private final FlexDirection direction;
    private final FlexWrap wrap;

    FlexFlow(FlexDirection direction, FlexWrap wrap) {
        this.direction = direction;
        this.wrap = wrap;
    }

    /** @return direction component of this preset */
    public FlexDirection getDirection() {
        return direction;
    }

    /** @return wrapping component of this preset */
    public FlexWrap getWrap() {
        return wrap;
    }
}
