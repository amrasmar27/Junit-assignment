package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import main.najah.code.Calculator;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Calculator Tests")
public class CalculatorTest {

    Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
        System.out.println("setup complete");
    }

    @AfterEach
    void tearDown() {
        System.out.println("test finished");
    }

    @Test
    @Order(1)
    @DisplayName("Valid add test")
    void testAddValid() {
        assertEquals(6, calc.add(1, 2, 3));
    }
    
    @Test
    @Order(2)
    @DisplayName("Valid divide test")
    void testDivideValid() {
        assertEquals(2, calc.divide(10, 5));
    }
    
    @Test
    @Order(3)
    @DisplayName("Invalid Test divide by zero ")
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> {
            calc.divide(10, 0);
        });
    }

    @Test
    @Order(4)
    @DisplayName("Test factorial with valid input")
    void testFactorialValid() {
        int result = calc.factorial(5);

        assertEquals(120, result);
        assertTrue(result > 0);
    }

    @Test
    @Order(5)
    @DisplayName("Test factorial with negative input")
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.factorial(-1);
        });
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5})
    @Order(6)
    @DisplayName("Test factorial with multiple inputs")
    void testFactorialParameterized(int input) {
        assertTrue(calc.factorial(input) > 0);
    }

    @Test
    @Order(7)
    @Timeout(1)
    @DisplayName("Test factorial completes within time limit")
    void testTimeout() {
        assertDoesNotThrow(() -> {
            calc.factorial(10);
        });
    }

//    @Test
//    @Disabled("Bug in divide method - will fix later")
//    @DisplayName("Disabled test example for divide negative numbers")
//    void testDisabled() {
//        assertEquals(-2, calc.divide(-4, 2));
//    }
    
    @BeforeAll
    static void beforeAll() {
        System.out.println("--------------------START TESTING--------------------");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("--------------------FINISH TESTING--------------------");
    }
}