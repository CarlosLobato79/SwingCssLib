package org.swingcss.flexbox;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.core.BoxComponent;

public class ParentContainerGenerator extends BoxComponent {
    /**
     * Constructor que inicializa el componente con la configuración Flexbox.
     *
     * @param container
     *         El componente de Swing asociado.
     * @param flexConfig
     *         La configuración Flexbox para el componente.
     * @param parentJFrame
     */
    public ParentContainerGenerator(javax.swing.JComponent container, FlexConfig flexConfig, javax.swing.JFrame parentJFrame) {
        super(container, flexConfig, parentJFrame);
    }
}
