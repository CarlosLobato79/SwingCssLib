package org.swingcss.config.flexbox;

import org.swingcss.properties.flexbox.AlignContent;
import org.swingcss.properties.flexbox.AlignItems;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexFlow;
import org.swingcss.properties.flexbox.FlexWrap;
import org.swingcss.properties.flexbox.JustifyContent;

/**
 * Immutable set of Flexbox-inspired layout properties for a Swing container.
 *
 * <p>Build instances with {@link Builder}. A property left unset is not explicitly
 * requested by the caller; the layout implementation can apply its default behavior.
 * This is a Java configuration API and does not parse CSS text.</p>
 *
 * <pre>{@code
 * FlexConfig config = new FlexConfig.Builder()
 *     .setFlexDirection(FlexDirection.ROW)
 *     .setJustifyContent(JustifyContent.CENTER)
 *     .setAlignItems(AlignItems.CENTER)
 *     .build();
 * }</pre>
 *
 * @see org.swingcss.ui.containers.FlexJPanel
 */
public class FlexConfig {

    private AlignContent alignContent = null;
    private FlexDirection flexDirection = null;
    private JustifyContent justifyContent = null;
    private AlignItems alignItems = null;
    private FlexFlow flow = null;
    private FlexWrap wrap = null;
    private int gap = 0;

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

    /** @return whether cross-axis line alignment was explicitly set */
    public boolean isAlignContentSet() {
        return this.alignContent != null;
    }

    /** @return whether the main-axis direction was explicitly set */
    public boolean isFlexDirectionSet() {
        return this.flexDirection != null;
    }

    /** @return whether main-axis distribution was explicitly set */
    public boolean isJustifyContentSet() {
        return this.justifyContent != null;
    }

    /** @return whether item alignment was explicitly set */
    public boolean isAlignItemsSet() {
        return this.alignItems != null;
    }

    /** @return whether a combined direction and wrapping preset was explicitly set */
    public boolean isFlowSet() {
        return this.flow != null;
    }

    /** @return whether wrapping behavior was explicitly set */
    public boolean isWrapSet() {
        return this.wrap != null;
    }

    /**
     * Returns whether one or more properties were left unset.
     *
     * @return {@code true} when at least one property is {@code null}
     */
    public boolean isAnyFieldNull() {
        return this.alignContent == null || this.flexDirection == null ||
            this.justifyContent == null || this.alignItems == null ||
            this.flow == null || this.wrap == null;
    }

    /** Returns the gap, in pixels, between adjacent flex items. */
    public int getGap() {
        return gap;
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

    /** Builder for {@link FlexConfig}. Unset properties remain {@code null}. */
    public static class Builder {

        private AlignContent alignContent;
        private FlexDirection flexDirection;
        private JustifyContent justifyContent;
        private AlignItems alignItems;
        private FlexFlow flow;
        private FlexWrap wrap;
        private int gap;

        /** Creates an empty builder. */
        public Builder() {
        }

        /** Sets cross-axis alignment for wrapped lines. */
        /** Sets cross-axis alignment for wrapped lines.
         * @param alignContent desired line alignment, or {@code null} to leave unset
         * @return this builder
         */
        public Builder setAlignContent(AlignContent alignContent) {
            this.alignContent = alignContent;
            return this;
        }

        /** Sets the main axis and item flow direction. */
        /** Sets the main axis and item flow direction.
         * @param flexDirection desired main-axis direction, or {@code null} to leave unset
         * @return this builder
         */
        public Builder setFlexDirection(FlexDirection flexDirection) {
            this.flexDirection = flexDirection;
            return this;
        }

        /** Sets distribution of items along the main axis. */
        /** Sets distribution of items along the main axis.
         * @param justifyContent distribution rule, or {@code null} to leave unset
         * @return this builder
         */
        public Builder setJustifyContent(JustifyContent justifyContent) {
            this.justifyContent = justifyContent;
            return this;
        }

        /** Sets alignment of items on the cross axis. */
        /** Sets alignment of items on the cross axis.
         * @param alignItems alignment rule, or {@code null} to leave unset
         * @return this builder
         */
        public Builder setAlignItems(AlignItems alignItems) {
            this.alignItems = alignItems;
            return this;
        }

        /** Sets direction and wrapping together using a {@link FlexFlow} preset. */
        /** Sets direction and wrapping together using a preset.
         * @param flow combined direction and wrapping, or {@code null} to leave unset
         * @return this builder
         */
        public Builder setFlow(FlexFlow flow) {
            this.flow = flow;
            return this;
        }

        /** Sets whether items wrap when they do not fit on one line. */
        /** Sets whether items wrap when they do not fit on one line.
         * @param wrap wrapping rule, or {@code null} to leave unset
         * @return this builder
         */
        public Builder setWrap(FlexWrap wrap) {
            this.wrap = wrap;
            return this;
        }

        /** Sets the gap, in pixels, between adjacent flex items. */
        public Builder setGap(int gap) {
            if (gap < 0) throw new IllegalArgumentException("gap must be zero or positive");
            this.gap = gap;
            return this;
        }

        /** Builds the configuration from the properties supplied so far. */
        /**
         * Builds the configuration from the properties supplied so far.
         * @return a new configuration instance
         */
        public FlexConfig build() {
            FlexConfig config = new FlexConfig();
            config.alignContent = this.alignContent;
            config.flexDirection = this.flexDirection;
            config.justifyContent = this.justifyContent;
            config.alignItems = this.alignItems;
            config.flow = this.flow;
            config.wrap = this.wrap;
            config.gap = this.gap;
            return config;
        }
    }
}
