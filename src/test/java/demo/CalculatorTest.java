package demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public final class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    public void add() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    public void subtract() {
        assertEquals(1, calculator.subtract(3, 2));
    }

    @Test
    public void divide() {
        assertEquals(2, calculator.divide(6, 3));
    }

    @Test
    public void divideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0));
    }
}
