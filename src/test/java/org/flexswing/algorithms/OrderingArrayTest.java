package org.flexswing.algorithms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderingArrayTest {
    private OrderingArray orderingArray = new OrderingArray();

    @Test
    void invert() {
        int originalInt[] =  {1,2,3,4,5};
        int expectedInt[] = {5,4,3,2,1};
        int resultInt[] = orderingArray.invert(originalInt);
        assertArrayEquals(resultInt, expectedInt);
    }

    @Test
    void invert2() {
        String originalString[] = {"1","2","3"};
        String expectedString[] = {"3","2","1"};
        String resultString[] = orderingArray.invert(originalString);
        assertArrayEquals(resultString, expectedString);
    }


    @Test
    void invert3() {
        Double originalDouble[] = {1.2,2.3,3.4};
        Double expectedDouble[] = {3.4,2.3,1.2};
        Double resultDouble[] = orderingArray.invert(originalDouble);
        assertArrayEquals(resultDouble, expectedDouble);
    }

}