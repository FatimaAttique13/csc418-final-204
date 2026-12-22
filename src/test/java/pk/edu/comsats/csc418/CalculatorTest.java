
package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void addsTwoNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void subtractsTwoNumbers() {
        assertEquals(4, calc.subtract(9, 5));
    }

    @Test
    void multipliesTwoNumbers() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void dividesTwoNumbers() {
        assertEquals(3, calc.divide(10, 3));
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(
                IllegalArgumentException.class,
                () -> calc.divide(1, 0)
        );
    }

    // Three additional tests for the personal score formula

    @Test
    void scoreForZero() {
        assertEquals(9, calc.score(0));
    }

    @Test
    void scoreForPositiveNumber() {
        assertEquals(26, calc.score(2));
    }

    @Test
    void scoreForNegativeNumber() {
        assertEquals(-7, calc.score(-2));
    }
}
