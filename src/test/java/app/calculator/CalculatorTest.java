package app.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void add_shouldWork() {
        assertEquals(5.7, calc.add(2.2, 3.5), 1e-9);
    }

    @Test
    void subtract_shouldWork() {
        assertEquals(-1.3, calc.subtract(2.2, 3.5), 1e-9);
    }

    @Test
    void multiply_shouldWork() {
        assertEquals(7.7, calc.multiply(2.2, 3.5), 1e-9);
    }

    @Test
    void divide_shouldWork() {
        assertEquals(2.0, calc.divide(7.0, 3.5), 1e-9);
    }

    @Test
    void divide_byZero_shouldThrowArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10.0, 0.0));
    }

    @Test
    void sqrt_positiveNumber_shouldWork() throws InvalidInputException {
        assertEquals(3.0, calc.sqrt(9.0), 1e-9);
    }

    @Test
    void sqrt_negativeNumber_shouldThrowInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> calc.sqrt(-16.0));
    }
}
