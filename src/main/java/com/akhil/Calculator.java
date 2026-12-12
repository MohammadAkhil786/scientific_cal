
package com.akhil;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void calculatorClassExists() {
        assertNotNull(Calculator.class);
    }

    @Test
    void calculatorClassHasCorrectName() {
        assertEquals("Calculator", Calculator.class.getSimpleName());
    }
}
