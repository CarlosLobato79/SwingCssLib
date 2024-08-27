package org.flexswing.enums.container;

/**
 * Enum que define las opciones de alineación del contenido dentro de un contenedor Flexbox.
 * Utilizado para especificar cómo se distribuye el espacio entre y alrededor de los elementos
 * en un contenedor Flexbox.
 */
public enum AlignContentEnum {

    /**
     * Alinea el contenido al inicio del contenedor.
     */
    START,

    /**
     * Alinea el contenido en el centro del contenedor.
     */
    CENTER,

    /**
     * Alinea el contenido al final del contenedor.
     */
    END,

    /**
     * Estira el contenido para ocupar todo el espacio disponible en el contenedor.
     */
    STRETCH,

    /**
     * Distribuye el espacio disponible uniformemente entre los elementos del contenedor.
     */
    BETWEEN,

    /**
     * Distribuye el espacio disponible uniformemente alrededor de los elementos del contenedor.
     */
    AROUND
}
