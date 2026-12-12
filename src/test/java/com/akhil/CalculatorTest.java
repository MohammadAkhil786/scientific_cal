
package com.akhil;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void testAddition() {
        assertEquals(8, Calculator.add(5, 3));
    }

    @Test
    void testSubtraction() {
        assertEquals(2, Calculator.subtract(5, 3));
    }

    @Test
    void testMultiplication() {
        assertEquals(15, Calculator.multiply(5, 3));
    }

    @Test
    void testDivision() {
        assertEquals(2.0, Calculator.divide(6, 3), 0.0001);
    }

    @Test
    void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class,
                () -> Calculator.divide(6, 0));
    }
}
