package org.swingcss.properties.flexbox;

import org.swingcss.layout.flexbox.FlexboxLayoutStrategy;
import org.swingcss.layout.flexbox.strategy.FlexDirectionImpl;

/**
 * Enum que define la dirección del layout en un contenedor Flexbox.
 * Utilizado para especificar la dirección en la que los elementos se distribuyen dentro del contenedor.
 */
public enum FlexDirection {

    /**
     * Dirección horizontal, de izquierda a derecha. Los elementos se colocan en una fila.
     */
    ROW ,

    /**
     * Dirección vertical, de arriba hacia abajo. Los elementos se colocan en una columna.
     */
    COLUMN ,

    /**
     * Dirección horizontal inversa, de derecha a izquierda. Los elementos se colocan en una fila en el orden inverso.
     */
    ROW_REVERSE ,

    /**
     * Dirección vertical inversa, de abajo hacia arriba. Los elementos se colocan en una columna en el orden inverso.
     */
    COLUMN_REVERSE


}
