package org.flexswing.enums.container;

/**
 * Enum que define la justificación del contenido dentro de un contenedor Flexbox.
 * Utilizado para especificar cómo se distribuye el espacio libre a lo largo del eje principal del contenedor.
 */
public enum JustifyContentEnum {

    /**
     * Justifica el contenido al inicio del contenedor.
     * Los elementos se alinean al borde inicial del contenedor.
     */
    FLEX_START,

    /**
     * Justifica el contenido al centro del contenedor.
     * Los elementos se alinean en el centro del contenedor, dejando espacio igual a ambos lados.
     */
    CENTER,

    /**
     * Justifica el contenido al final del contenedor.
     * Los elementos se alinean al borde final del contenedor.
     */
    FLEX_END,

    /**
     * Distribuye el espacio igual entre los elementos, dejando el espacio libre al inicio y al final.
     * Los elementos se distribuyen uniformemente con el mismo espacio entre ellos, pero no se incluyen márgenes adicionales en los extremos.
     */
    SPACE_BETWEEN,

    /**
     * Distribuye el espacio igual alrededor de cada elemento.
     * Los elementos tienen un espacio igual a su alrededor, incluyendo espacio adicional en los extremos del contenedor.
     */
    SPACE_AROUND,

    /**
     * Distribuye el espacio igual entre los elementos, incluyendo el espacio libre al inicio y al final.
     * Los elementos se distribuyen uniformemente a lo largo del eje principal, incluyendo espacio adicional en los extremos del contenedor.
     */
    SPACE_EVENLY
}
