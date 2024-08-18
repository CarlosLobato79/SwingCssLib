package org.flexswing.components;

import org.flexswing.enums.container.*;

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
    private DirectionEnum direction = null;
    private JustifyContentEnum justifyContent = null;
    private AlignItemsEnum alignItems = null;
    private FlowEnum flexBoxFlowEnum = null;
    private WrapEnum wrapEnum = null;

    /**
     * Obtiene la alineación del contenedor Flexbox.
     *
     * @return La alineación configurada del contenedor Flexbox. Puede ser uno de los valores definidos en
     *         {@link AlignContentEnum}.
     */
    public AlignContentEnum getAlignContent() {
        return alignContent;
    }

    /**
     * Establece la alineación del contenedor Flexbox.
     *
     * @param alignContent La alineación a aplicar. Debe ser uno de los valores definidos en
     *                     {@link AlignContentEnum}.
     */
    public void setAlignContent(AlignContentEnum alignContent) {
        this.alignContent = alignContent;
    }

    /**
     * Obtiene la dirección de distribución del contenedor Flexbox.
     *
     * @return La dirección configurada del contenedor Flexbox. Puede ser uno de los valores definidos en
     *         {@link DirectionEnum}.
     */
    public DirectionEnum getDirection() {
        return direction;
    }

    /**
     * Establece la dirección de distribución del contenedor Flexbox.
     *
     * @param direction La dirección a aplicar. Debe ser uno de los valores definidos en
     *                  {@link DirectionEnum}.
     */
    public void setDirection(DirectionEnum direction) {
        this.direction = direction;
    }

    /**
     * Obtiene la justificación del contenido dentro del contenedor Flexbox.
     *
     * @return La justificación configurada del contenedor Flexbox. Puede ser uno de los valores definidos en
     *         {@link JustifyContentEnum}.
     */
    public JustifyContentEnum getJustifyContent() {
        return justifyContent;
    }

    /**
     * Establece la justificación del contenido dentro del contenedor Flexbox.
     *
     * @param justifyContent La justificación a aplicar. Debe ser uno de los valores definidos en
     *                       {@link JustifyContentEnum}.
     */
    public void setJustifyContent(JustifyContentEnum justifyContent) {
        this.justifyContent = justifyContent;
    }

    /**
     * Obtiene la alineación de los ítems dentro del contenedor Flexbox.
     *
     * @return La alineación de los ítems configurada. Puede ser uno de los valores definidos en
     *         {@link AlignItemsEnum}.
     */
    public AlignItemsEnum getAlignItems() {
        return alignItems;
    }

    /**
     * Establece la alineación de los ítems dentro del contenedor Flexbox.
     *
     * @param alignItems La alineación de los ítems a aplicar. Debe ser uno de los valores definidos en
     *                   {@link AlignItemsEnum}.
     */
    public void setAlignItems(AlignItemsEnum alignItems) {
        this.alignItems = alignItems;
    }

    /**
     * Obtiene el flujo de los ítems dentro del contenedor Flexbox.
     *
     * @return El flujo de los ítems configurado. Puede ser uno de los valores definidos en
     *         {@link FlowEnum}.
     */
    public FlowEnum getFlexBoxFlow() {
        return flexBoxFlowEnum;
    }

    /**
     * Establece el flujo de los ítems dentro del contenedor Flexbox.
     *
     * @param flexBoxFlowEnum El flujo de los ítems a aplicar. Debe ser uno de los valores definidos en
     *                    {@link FlowEnum}.
     */
    public void setFlexBoxFlow(FlowEnum flexBoxFlowEnum) {
        this.flexBoxFlowEnum = flexBoxFlowEnum;
    }

    /**
     * Obtiene el ajuste de los ítems cuando no caben en una sola línea dentro del contenedor Flexbox.
     *
     * @return El ajuste de los ítems configurado. Puede ser uno de los valores definidos en
     *         {@link WrapEnum}.
     */
    public WrapEnum getFlexboxWrap() {
        return wrapEnum;
    }

    /**
     * Establece el ajuste de los ítems cuando no caben en una sola línea dentro del contenedor Flexbox.
     *
     * @param wrapEnum El ajuste de los ítems a aplicar. Debe ser uno de los valores definidos en
     *                    {@link WrapEnum}.
     */
    public void setFlexboxWrap(WrapEnum wrapEnum) {
        this.wrapEnum = wrapEnum;
    }

    @Override
    public String toString() {
        return "FlexConfig{" +
                "alignContent=" + alignContent +
                ", direction=" + direction +
                ", justifyContent=" + justifyContent +
                ", alignItems=" + alignItems +
                ", flexBoxFlow=" + flexBoxFlowEnum +
                ", wrapEnum=" + wrapEnum +
                '}';
    }
}
