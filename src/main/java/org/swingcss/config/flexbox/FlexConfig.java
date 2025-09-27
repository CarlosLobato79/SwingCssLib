package org.swingcss.config.flexbox;

import org.swingcss.properties.flexbox.AlignContent;
import org.swingcss.properties.flexbox.AlignItems;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexFlow;
import org.swingcss.properties.flexbox.FlexWrap;
import org.swingcss.properties.flexbox.JustifyContent;

/**
 * Clase que representa la configuración de Flexbox para un contenedor. Esta clase permite definir
 * la alineación, dirección y justificación del contenido dentro de un contenedor Flexbox, además de
 * la alineación de los ítems, el flujo de los ítems y el ajuste de los ítems cuando no caben en una
 * sola línea.
 * <p>
 * La configuración de Flexbox se usa para aplicar estilos y comportamientos similares a los del
 * Flexbox en CSS para la distribución de componentes en un contenedor de la biblioteca FlexSwing.
 */
public class FlexConfig {

    private AlignContent alignContent = null;
    private FlexDirection flexDirection = null;
    private JustifyContent justifyContent = null;
    private AlignItems alignItems = null;
    private FlexFlow flow = null;
    private FlexWrap wrap = null;

    // Constructor privado para que solo pueda ser instanciado desde el Builder
    private FlexConfig() {
    }

    // Getters para acceder a los valores de las propiedades

    /**
     * Obtiene la alineación del contenido.
     *
     * @return La alineación del contenido.
     */
    public AlignContent getAlignContent() {
        return alignContent;
    }

    /**
     * Obtiene la dirección de flexión.
     *
     * @return La dirección de flexión.
     */
    public FlexDirection getFlexDirection() {
        return flexDirection;
    }

    /**
     * Obtiene la justificación del contenido.
     *
     * @return La justificación del contenido.
     */
    public JustifyContent getJustifyContent() {
        return justifyContent;
    }

    /**
     * Obtiene la alineación de los ítems.
     *
     * @return La alineación de los ítems.
     */
    public AlignItems getAlignItems() {
        return alignItems;
    }

    /**
     * Obtiene el flujo de los ítems.
     *
     * @return El flujo de los ítems.
     */
    public FlexFlow getFlow() {
        return flow;
    }

    /**
     * Obtiene el ajuste (wrap) de los ítems.
     *
     * @return El ajuste (wrap) de los ítems.
     */
    public FlexWrap getWrap() {
        return wrap;
    }

    public boolean isAlignContentSet() {
        return this.alignContent != null;
    }

    public boolean isFlexDirectionSet() {
        return this.flexDirection != null;
    }

    public boolean isJustifyContentSet() {
        return this.justifyContent != null;
    }

    public boolean isAlignItemsSet() {
        return this.alignItems != null;
    }

    public boolean isFlowSet() {
        return this.flow != null;
    }

    public boolean isWrapSet() {
        return this.wrap != null;
    }

    public boolean isAnyFieldNull() {
        return this.alignContent == null || this.flexDirection == null ||
            this.justifyContent == null || this.alignItems == null ||
            this.flow == null || this.wrap == null;
    }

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

    /**
     * Clase interna estática para implementar el patrón Builder.
     */
    public static class Builder {

        private AlignContent alignContent;
        private FlexDirection flexDirection;
        private JustifyContent justifyContent;
        private AlignItems alignItems;
        private FlexFlow flow;
        private FlexWrap wrap;

        public Builder() {
        }

        public Builder setAlignContent(AlignContent alignContent) {
            this.alignContent = alignContent;
            return this;
        }

        public Builder setFlexDirection(FlexDirection flexDirection) {
            this.flexDirection = flexDirection;
            return this;
        }

        public Builder setJustifyContent(JustifyContent justifyContent) {
            this.justifyContent = justifyContent;
            return this;
        }

        public Builder setAlignItems(AlignItems alignItems) {
            this.alignItems = alignItems;
            return this;
        }

        public Builder setFlow(FlexFlow flow) {
            this.flow = flow;
            return this;
        }

        public Builder setWrap(FlexWrap wrap) {
            this.wrap = wrap;
            return this;
        }

        public FlexConfig build() {
            FlexConfig config = new FlexConfig();
            config.alignContent = this.alignContent;
            config.flexDirection = this.flexDirection;
            config.justifyContent = this.justifyContent;
            config.alignItems = this.alignItems;
            config.flow = this.flow;
            config.wrap = this.wrap;
            return config;
        }
    }
}
