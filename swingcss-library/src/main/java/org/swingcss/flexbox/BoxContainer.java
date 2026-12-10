package org.swingcss.flexbox;

import org.swingcss.core.BoxComponent;
import org.swingcss.config.flexbox.FlexConfig;

import javax.swing.*;

/**
 * Clase que representa un contenedor en FlexSwing que utiliza el modelo Flexbox.
 *
 * Un `BoxContainer` es un tipo de {@link BoxComponent} que puede contener otros
 * {@link BoxComponent}, incluidos otros {@link BoxContainer}. Este contenedor
 * aplica las reglas de distribución y alineación de Flexbox para organizar sus
 * elementos hijos.
 *
 * <p>El `BoxContainer` gestiona la disposición de sus componentes hijos siguiendo las reglas
 * de Flexbox y actualiza su diseño cuando se producen cambios en el tamaño del contenedor.</p>
 *
 * @see BoxComponent
 */
public class BoxContainer extends BoxComponent {

    /**
     * Constructor que inicializa el `BoxContainer` con la configuración Flexbox y
     * establece un listener para manejar los eventos de cambio de tamaño del contenedor.
     *
     * @param container El componente de Swing que actúa como contenedor.
     * @param flexConfig La configuración Flexbox que se aplicará al contenedor.
     */
    public BoxContainer(JComponent container, FlexConfig flexConfig, JFrame parentJFrame) {
        super(container, flexConfig, parentJFrame);
    }


}
