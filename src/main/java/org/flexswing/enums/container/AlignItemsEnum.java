package org.flexswing.enums.container;

/**
 * Enum que define las opciones de alineación de los elementos dentro de un contenedor Flexbox.
 * Utilizado para especificar cómo se alinean los elementos a lo largo del eje transversal en un contenedor Flexbox.
 */
public enum AlignItemsEnum {

    /**
     * Alinea los elementos al inicio del contenedor en el eje transversal.
     */
    FLEX_START,

    /**
     * Alinea los elementos al final del contenedor en el eje transversal.
     */
    FLEX_END,

    /**
     * Alinea los elementos en el centro del contenedor en el eje transversal.
     */
    CENTER,

    /**
     * Estira los elementos para ocupar todo el espacio disponible en el eje transversal.
     */
    STRETCH,

    /**
     * Alinea los elementos de acuerdo con la línea base del texto en el eje transversal.
     */
    BASELINE
}
