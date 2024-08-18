package org.flexswing.enums;

/**
 * Enum que define las opciones de alineación de los componentes dentro de un contenedor Flexbox.
 */
public enum FlexboxAlignment {
    /**
     * Alinea los componentes al centro del contenedor.
     */
    CENTER,

    /**
     * Alinea los componentes al inicio del contenedor.
     */
    START,

    /**
     * Alinea los componentes al final del contenedor.
     */
    END,

    /**
     * Alinea los componentes al inicio y al final del contenedor, dejando espacio entre ellos.
     */
    SPACE_BETWEEN,

    /**
     * Alinea los componentes al inicio y al final del contenedor, con espacio igual entre ellos.
     */
    SPACE_AROUND,

    /**
     * Alinea los componentes al centro y distribuye el espacio igual entre ellos.
     */
    SPACE_EVENLY
}