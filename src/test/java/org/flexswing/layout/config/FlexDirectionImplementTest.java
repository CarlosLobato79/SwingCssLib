package org.flexswing.layout.config;

import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class FlexDirectionImplementTest {

    private final FlexDirectionImplement flexDirectionImplement = new FlexDirectionImplement();

    @Test
    void testRowReverse() {
        // Setup
        Component c1 = new Button("Button 1");
        Component c2 = new Button("Button 2");
        Component c3 = new Button("Button 3");
        Component[] components = {c1, c2, c3};

        // Act
        Component[] result = flexDirectionImplement.rowReverse(null, components);

        // Assert
        assertArrayEquals(new Component[]{c3, c2, c1}, result);
    }

}