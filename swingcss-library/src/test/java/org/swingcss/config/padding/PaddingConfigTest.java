package org.swingcss.config.padding;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PaddingConfigTest {
    @Test
    public void twoValuesApplySymmetricallyByAxis() {
        PaddingConfig padding = new PaddingConfig(5, 9);
        assertEquals(5, padding.getPaddingUp());
        assertEquals(5, padding.getPaddingBottom());
        assertEquals(9, padding.getPaddingLeft());
        assertEquals(9, padding.getPaddingRight());
    }

    @Test
    public void fourValuesUseDocumentedSideOrder() {
        PaddingConfig padding = new PaddingConfig(1, 2, 3, 4);
        assertEquals(1, padding.getPaddingUp());
        assertEquals(2, padding.getPaddingLeft());
        assertEquals(3, padding.getPaddingRight());
        assertEquals(4, padding.getPaddingBottom());
    }
}
