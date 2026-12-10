package org.swingcss.layout.flexbox;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexFlow;
import org.swingcss.properties.flexbox.FlexWrap;
import org.swingcss.layout.flexbox.strategy.AlignContentImpl;
import org.swingcss.layout.flexbox.strategy.AlignItemsImpl;
import org.swingcss.layout.flexbox.strategy.FlexDirectionImpl;
import org.swingcss.layout.flexbox.strategy.FlexWrapImpl;
import org.swingcss.layout.flexbox.strategy.JustifyContentImpl;

import java.awt.Component;
import java.util.Objects;
import java.util.function.BiConsumer;

/**
 * Coordinates the Flexbox property strategies in the order they are applied
 * to a container. The callback lets the Swing container refresh its children
 * between stages while preserving its original sizing behavior.
 */
public final class FlexboxImpl {

    private final FlexDirectionImpl flexDirection = new FlexDirectionImpl();
    private final AlignItemsImpl alignItems = new AlignItemsImpl();
    private final AlignContentImpl alignContent = new AlignContentImpl();
    private final JustifyContentImpl justifyContent = new JustifyContentImpl();
    private final FlexWrapImpl flexWrap = new FlexWrapImpl();

    /**
     * Applies configured properties in the library's current cascade order.
     * The callback receives each intermediate child array and whether that
     * stage establishes the new baseline bounds.
     */
    public Component[] apply(
            Component container,
            FlexConfig config,
            Component[] children,
            boolean initialConfigApply,
            BiConsumer<Component[], Boolean> afterEachStage) {

        Objects.requireNonNull(container, "container must not be null");
        Objects.requireNonNull(config, "config must not be null");
        Objects.requireNonNull(children, "children must not be null");
        Objects.requireNonNull(afterEachStage, "afterEachStage must not be null");

        FlexFlow flow = config.getFlow();
        FlexDirection direction = config.getFlexDirection() != null
                ? config.getFlexDirection()
                : flow == null ? null : flow.getDirection();
        FlexWrap wrap = config.getWrap() != null
                ? config.getWrap()
                : flow == null ? null : flow.getWrap();
        FlexConfig effectiveConfig = new FlexConfig.Builder()
                .setFlexDirection(direction)
                .setWrap(wrap)
                .setAlignItems(config.getAlignItems())
                .setAlignContent(config.getAlignContent())
                .setJustifyContent(config.getJustifyContent())
                .setFlow(flow)
                .build();

        Component[] result = children.clone();

        if (direction != null) {
            result = flexDirection.apply(container, direction, result, effectiveConfig, initialConfigApply);
            afterEachStage.accept(result, true);
        }

        if (wrap != null) {
            result = flexWrap.apply(container, wrap, result, effectiveConfig, initialConfigApply);
            afterEachStage.accept(result, false);
        }

        if (config.getAlignContent() != null) {
            result = alignContent.apply(container, config.getAlignContent(), result, effectiveConfig, initialConfigApply);
            afterEachStage.accept(result, false);
        }

        if (config.getJustifyContent() != null) {
            result = justifyContent.apply(container, config.getJustifyContent(), result, effectiveConfig, initialConfigApply);
            afterEachStage.accept(result, false);
        }

        if (config.isAlignItemsSet()) {
            result = alignItems.apply(container, config.getAlignItems(), result, effectiveConfig, initialConfigApply);
            afterEachStage.accept(result, false);
        }

        return result;
    }
}
