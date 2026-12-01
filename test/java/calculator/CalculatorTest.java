package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Typical case: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // Negatives, mixed signs, zeros and decimals.
    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({
            "-2, -3, -5",
            "-2, 5, 3",
            "7, 0, 7",
            "0, 0, 0",
            "0.1, 0.2, 0.3",
            "1.5, 2.5, 4.0"
    })
    void addVariousCases(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // Argument order, negatives and decimals.
    @ParameterizedTest(name = "{0} - {1} = {2}")
    @CsvSource({
            "5, 3, 2",
            "3, 5, -2",
            "-3, -5, 2",
            "0, 4, -4",
            "2.5, 0.5, 2"
    })
    void subtractVariousCases(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // Signs, zero and decimals.
    @ParameterizedTest(name = "{0} * {1} = {2}")
    @CsvSource({
            "3, 4, 12",
            "-3, 4, -12",
            "3, -4, -12",
            "-3, -4, 12",
            "5, 0, 0",
            "2.5, 4, 10",
            "0.5, 0.5, 0.25"
    })
    void multiplyVariousCases(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // Exact, non-integer results, signs and decimal divisor.
    @ParameterizedTest(name = "{0} / {1} = {2}")
    @CsvSource({
            "10, 2, 5",
            "7, 2, 3.5",
            "1, 3, 0.3333333333333333",
            "-9, 3, -3",
            "1, 0.5, 2",
            "0, 5, 0"
    })
    void divideVariousCases(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    // Division by zero is undefined.
    @Test
    void divideByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    // Zero divided by zero is undefined.
    @Test
    void divideZeroByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    // Positive exponents and negative bases.
    @ParameterizedTest(name = "{0} ^ {1} = {2}")
    @CsvSource({
            "2, 10, 1024",
            "1.5, 2, 2.25",
            "-2, 3, -8",
            "-2, 2, 4",
            "0, 5, 0"
    })
    void powerPositiveExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // Any number to the power 0 is 1.
    @Test
    void powerZeroExponentReturnsOne() {
        assertEquals(1.0, calculator.power(5, 0), DELTA);
        assertEquals(1.0, calculator.power(-3, 0), DELTA);
        assertEquals(1.0, calculator.power(0, 0), DELTA);
    }

    // Negative exponents.
    @ParameterizedTest(name = "{0} ^ {1} = {2}")
    @CsvSource({
            "2, -2, 0.25",
            "10, -1, 0.1",
            "-2, -1, -0.5"
    })
    void powerNegativeExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // Zero to a negative power is undefined.
    @Test
    void powerZeroToNegativeThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -5));
    }

    // Perfect squares, zero and non-perfect values.
    @ParameterizedTest(name = "sqrt({0}) = {1}")
    @CsvSource({
            "16, 4",
            "2, 1.4142135623730951",
            "0, 0",
            "0.25, 0.5"
    })
    void sqrtVariousCases(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    // Square root of a negative number is not real.
    @Test
    void sqrtNegativeThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-4));
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-0.001));
    }

    // 0!, 1!, typical values and largest value that fits in long (20!).
    @ParameterizedTest(name = "{0}! = {1}")
    @CsvSource({
            "0, 1",
            "1, 1",
            "5, 120",
            "10, 3628800",
            "20, 2432902008176640000"
    })
    void factorialValidCases(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    // Factorial is not defined for negative numbers.
    @Test
    void factorialNegativeThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-10));
    }

    // n > 20 does not fit in long.
    @Test
    void factorialOverflowThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
        assertThrows(ArithmeticException.class, () -> calculator.factorial(100));
    }
}
