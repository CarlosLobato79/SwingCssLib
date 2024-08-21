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
    private FlowEnum flow = null;
    private WrapEnum wrap = null;

    public AlignContentEnum getAlignContent() {
        return alignContent;
    }

    public void setAlignContent(AlignContentEnum alignContent) {
        this.alignContent = alignContent;
    }

    public DirectionEnum getDirection() {
        return direction;
    }

    public void setDirection(DirectionEnum direction) {
        this.direction = direction;
    }

    public JustifyContentEnum getJustifyContent() {
        return justifyContent;
    }

    public void setJustifyContent(JustifyContentEnum justifyContent) {
        this.justifyContent = justifyContent;
    }

    public AlignItemsEnum getAlignItems() {
        return alignItems;
    }

    public void setAlignItems(AlignItemsEnum alignItems) {
        this.alignItems = alignItems;
    }

    public FlowEnum getFlow() {
        return flow;
    }

    public void setFlow(FlowEnum flow) {
        this.flow = flow;
    }

    public WrapEnum getWrap() {
        return wrap;
    }

    public void setWrap(WrapEnum wrap) {
        this.wrap = wrap;
    }

    @Override
    public String toString() {
        return "FlexConfig{" +
                "alignContent=" + alignContent +
                ", direction=" + direction +
                ", justifyContent=" + justifyContent +
                ", alignItems=" + alignItems +
                ", flow=" + flow +
                ", wrap=" + wrap +
                '}';
    }
}
