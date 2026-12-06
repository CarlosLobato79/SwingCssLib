package org.swingcss.config.margin;

import org.junit.Test;

import static org.junit.Assert.*;

public class MarginConfigTest {
    @Test
    public void allSidesConstructorAppliesSameMargin() {
        MarginConfig margin = new MarginConfig(7);
        assertEquals(7, margin.getTop());
        assertEquals(7, margin.getRight());
        assertEquals(7, margin.getBottom());
        assertEquals(7, margin.getLeft());
    }

    @Test
    public void fourSideConstructorUsesCssOrder() {
        MarginConfig margin = new MarginConfig(1, 2, 3, 4);
        assertEquals(1, margin.getTop());
        assertEquals(2, margin.getRight());
        assertEquals(3, margin.getBottom());
        assertEquals(4, margin.getLeft());
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsNegativeValues() {
        new MarginConfig(0, -1, 0, 0);
    }
}
