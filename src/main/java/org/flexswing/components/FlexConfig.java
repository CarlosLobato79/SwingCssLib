package org.flexswing.components;

import org.flexswing.enums.container.*;
import org.flexswing.layout.boxconfig.BoxModelJPanel;

/**
 * Clase que representa la configuración de Flexbox para un contenedor.
 * Esta clase permite definir la alineación, dirección y justificación del contenido dentro de un contenedor Flexbox,
 * además de la alineación de los ítems, el flujo de los ítems y el ajuste de los ítems cuando no caben en una sola línea.
 *
 * La configuración de Flexbox se usa para aplicar estilos y comportamientos similares a los del Flexbox en CSS
 * para la distribución de componentes en un contenedor de la biblioteca FlexSwing.
 */
public class FlexConfig {

    private AlignContentEnum alignContent = null;
    private FlexDirectionEnum flexDirection = null;
    private JustifyContentEnum justifyContent = null;
    private AlignItemsEnum alignItems = null;
    private FlexFlowEnum flow = null;
    private FlexWrapEnum wrap = null;

    /**
     * Obtiene la configuración de alineación del contenido.
     *
     * @return La alineación del contenido.
     */
    public AlignContentEnum getAlignContent() {
        return alignContent;
    }

    /**
     * Establece la configuración de alineación del contenido.
     *
     * @param alignContent La alineación del contenido a establecer.
     */
    public void setAlignContent(AlignContentEnum alignContent) {
        this.alignContent = alignContent;
    }

    /**
     * Obtiene la dirección de flexión del contenedor.
     *
     * @return La dirección de flexión.
     */
    public FlexDirectionEnum getFlexDirection() {
        return this.flexDirection;
    }

    /**
     * Establece la dirección de flexión del contenedor.
     *
     * @param flexDirection La dirección de flexión a establecer.
     */
    public void setFlexDirection(FlexDirectionEnum flexDirection) {
        this.flexDirection = flexDirection;
    }

    /**
     * Obtiene la configuración de justificación del contenido.
     *
     * @return La justificación del contenido.
     */
    public JustifyContentEnum getJustifyContent() {
        return justifyContent;
    }

    /**
     * Establece la configuración de justificación del contenido.
     *
     * @param justifyContent La justificación del contenido a establecer.
     */
    public void setJustifyContent(JustifyContentEnum justifyContent) {
        this.justifyContent = justifyContent;
    }

    /**
     * Obtiene la configuración de alineación de los ítems.
     *
     * @return La alineación de los ítems.
     */
    public AlignItemsEnum getAlignItems() {
        return alignItems;
    }

    /**
     * Establece la configuración de alineación de los ítems.
     *
     * @param alignItems La alineación de los ítems a establecer.
     */
    public void setAlignItems(AlignItemsEnum alignItems) {
        this.alignItems = alignItems;
    }

    /**
     * Obtiene la configuración de flujo de los ítems.
     *
     * @return El flujo de los ítems.
     */
    public FlexFlowEnum getFlow() {
        return flow;
    }

    /**
     * Establece la configuración de flujo de los ítems.
     *
     * @param flow El flujo de los ítems a establecer.
     */
    public void setFlow(FlexFlowEnum flow) {
        this.flow = flow;
    }

    /**
     * Obtiene la configuración de ajuste (wrap) de los ítems.
     *
     * @return La configuración de ajuste (wrap) de los ítems.
     */
    public FlexWrapEnum getWrap() {
        return wrap;
    }

    /**
     * Establece la configuración de ajuste (wrap) de los ítems.
     *
     * @param wrap La configuración de ajuste (wrap) a establecer.
     */
    public void setWrap(FlexWrapEnum wrap) {
        this.wrap = wrap;
    }

    /**
     * Devuelve una representación en forma de cadena de la configuración de Flexbox.
     *
     * @return Una cadena que representa la configuración de Flexbox.
     */


    @Override
    public String toString() {
        return "FlexConfig{" +
                "alignContent=" + alignContent +
                ", direction=" + flexDirection +
                ", justifyContent=" + justifyContent +
                ", alignItems=" + alignItems +
                ", flow=" + flow +
                ", wrap=" + wrap +
                '}';
    }
}
