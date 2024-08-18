package org.flexswing.enums.container;

/**
 * Enum que define la justificación del contenido dentro de un contenedor Flexbox.
 */
public enum JustifyContentEnum {
    /**
     * Justifica el contenido al inicio del contenedor.
     */
    FLEX_START,

    /**
     * Justifica el contenido al centro del contenedor.
     */
    CENTER,

    /**
     * Justifica el contenido al final del contenedor.
     */
    FLEX_END,

    /**
     * Distribuye el espacio igual entre los elementos, dejando el espacio libre al inicio y al final.
     */
    SPACE_BETWEEN,

    /**
     * Distribuye el espacio igual alrededor de cada elemento.
     */
    SPACE_AROUND,

    /**
     * Distribuye el espacio igual entre los elementos, incluyendo el espacio libre al inicio y al final.
     */
    SPACE_EVENLY
}