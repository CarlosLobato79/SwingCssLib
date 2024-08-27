package org.flexswing.flexbox;

import org.flexswing.components.FlexComponent;
import org.flexswing.components.FlexConfig;

import javax.swing.*;

/**
 * Clase que representa un contenedor en FlexSwing que utiliza el modelo Flexbox.
 *
 * Un `FlexContainer` es un tipo de {@link FlexComponent} que puede contener otros
 * {@link FlexComponent}, incluidos otros {@link FlexContainer}. Este contenedor
 * aplica las reglas de distribución y alineación de Flexbox para organizar sus
 * elementos hijos.
 *
 * <p>El `FlexContainer` gestiona la disposición de sus componentes hijos siguiendo las reglas
 * de Flexbox y actualiza su diseño cuando se producen cambios en el tamaño del contenedor.</p>
 *
 * @see FlexComponent
 */
public class FlexContainer extends FlexComponent  {

    /**
     * Constructor que inicializa el `FlexContainer` con la configuración Flexbox y
     * establece un listener para manejar los eventos de cambio de tamaño del contenedor.
     *
     * @param container El componente de Swing que actúa como contenedor.
     * @param flexConfig La configuración Flexbox que se aplicará al contenedor.
     */
    public FlexContainer(JComponent container, FlexConfig flexConfig, JFrame parentJFrame) {
        super(container, flexConfig, parentJFrame);
    }


}
