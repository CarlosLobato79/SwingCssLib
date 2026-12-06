package org.swingcss.config.flexbox;

import org.junit.Test;
import org.swingcss.properties.flexbox.AlignItems;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexFlow;
import org.swingcss.properties.flexbox.FlexWrap;

import static org.junit.Assert.*;

public class FlexConfigTest {
    @Test
    public void builderPreservesConfiguredValuesAndUnsetProperties() {
        FlexConfig config = new FlexConfig.Builder()
                .setFlow(FlexFlow.ROW_WRAP)
                .setFlexDirection(FlexDirection.COLUMN)
                .setWrap(FlexWrap.NOWRAP)
                .setAlignItems(AlignItems.CENTER)
                .build();

        assertEquals(FlexFlow.ROW_WRAP, config.getFlow());
        assertEquals(FlexDirection.COLUMN, config.getFlexDirection());
        assertEquals(FlexWrap.NOWRAP, config.getWrap());
        assertEquals(AlignItems.CENTER, config.getAlignItems());
        assertNull(config.getAlignContent());
        assertTrue(config.isFlexDirectionSet());
        assertFalse(config.isAlignContentSet());
        assertTrue(config.isAnyFieldNull());
    }
}
