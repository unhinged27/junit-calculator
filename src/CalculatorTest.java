import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    Calculator calc = new Calculator();

    // ---------------- ADD ----------------
    @Test
    void testAddPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void testAddNegative() {
        assertEquals(-5, calc.add(-2, -3));
    }

    @Test
    void testAddMixed() {
        assertEquals(1, calc.add(-2, 3));
    }

    @Test
    void testAddZero() {
        assertEquals(5, calc.add(5, 0));
    }

    // ---------------- SUBTRACT ----------------
    @Test
    void testSubtractPositive() {
        assertEquals(1, calc.subtract(3, 2));
    }

    @Test
    void testSubtractNegative() {
        assertEquals(-1, calc.subtract(-3, -2));
    }

    @Test
    void testSubtractMixed() {
        assertEquals(-5, calc.subtract(-2, 3));
    }

    // ---------------- MULTIPLY ----------------
    @Test
    void testMultiplyPositive() {
        assertEquals(6, calc.multiply(2, 3));
    }

    @Test
    void testMultiplyWithZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    void testMultiplyNegative() {
        assertEquals(-6, calc.multiply(-2, 3));
    }

    // ---------------- DIVIDE ----------------
    @Test
    void testDivideNormal() {
        assertEquals(2.5, calc.divide(5, 2));
    }

    @Test
    void testDivideNegative() {
        assertEquals(-2.0, calc.divide(-4, 2));
    }

    @Test
    void testDivideByZero() {
        Exception exception = assertThrows(ArithmeticException.class, () -> {
            calc.divide(5, 0);
        });
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    // ---------------- MODULUS ----------------
    @Test
    void testModulusNormal() {
        assertEquals(1, calc.modulus(5, 2));
    }

    @Test
    void testModulusZero() {
        assertEquals(0, calc.modulus(4, 2));
    }
}
