package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Recipe Tests")
@Execution(ExecutionMode.CONCURRENT)
public class RecipeTest {

    Recipe recipe;

    @BeforeAll
    static void beforeAll() {
        System.out.println("===== START RECIPE TESTS =====");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("===== END RECIPE TESTS =====");
    }

    @BeforeEach
    void setUp() {
        recipe = new Recipe();
    }

    @AfterEach
    void tearDown() {
        recipe = null;
    }

    // ---------------- NAME ----------------
    @Test
    @Order(1)
    @DisplayName("Valid name test")
    void testNameValid() {
        recipe.setName("Latte");
        assertEquals("Latte", recipe.getName());
    }

    @Test
    @Order(2)
    @DisplayName("Null name test")
    void testNameNull() {
        recipe.setName(null);
        assertEquals("", recipe.getName());
    }

    // ---------------- PRICE ----------------
    @Test
    @Order(3)
    @DisplayName("Valid price")
    void testPriceValid() throws Exception {
        recipe.setPrice("50");

        assertEquals(50, recipe.getPrice());
        assertTrue(recipe.getPrice() > 0);
    }

    @Test
    @Order(4)
    @DisplayName("Invalid price (negative)")
    void testPriceNegative() {
        assertThrows(RecipeException.class, () -> recipe.setPrice("-10"));
    }

    @Test
    @Order(5)
    @DisplayName("Invalid price (not number)")
    void testPriceNotNumber() {
        assertThrows(RecipeException.class, () -> recipe.setPrice("abc"));
    }

    // ---------------- COFFEE ----------------
    @Test
    @Order(6)
    void testCoffeeValid() throws Exception {
        recipe.setAmtCoffee("3");

        assertEquals(3, recipe.getAmtCoffee());
        assertTrue(recipe.getAmtCoffee() >= 0);
    }

    @Test
    @Order(7)
    void testCoffeeInvalid() {
        assertThrows(RecipeException.class, () -> recipe.setAmtCoffee("xyz"));
    }

    // ---------------- MILK ----------------
    @Test
    @Order(8)
    void testMilkValid() throws Exception {
        recipe.setAmtMilk("2");

        assertEquals(2, recipe.getAmtMilk());
    }

    // ---------------- SUGAR ----------------
    @Test
    @Order(9)
    void testSugarNegative() {
        assertThrows(RecipeException.class, () -> recipe.setAmtSugar("-1"));
    }

    // ---------------- CHOCOLATE ----------------
    @Test
    @Order(10)
    void testChocolateValid() throws Exception {
        recipe.setAmtChocolate("4");

        assertEquals(4, recipe.getAmtChocolate());
        assertTrue(recipe.getAmtChocolate() >= 0);
    }

    @Test
    @Order(11)
    void testChocolateInvalid() {
        assertThrows(RecipeException.class, () -> recipe.setAmtChocolate("abc"));
    }

    // ---------------- PARAMETERIZED ----------------
    @ParameterizedTest
    @ValueSource(strings = {"1", "2", "3", "10"})
    @Order(12)
    void testPriceParameterized(String input) throws Exception {
        recipe.setPrice(input);

        assertTrue(recipe.getPrice() > 0);
        assertEquals(Integer.parseInt(input), recipe.getPrice());
    }

    // ---------------- TIMEOUT ----------------
    @Test
    @Order(13)
    @Timeout(1)
    void testTimeout() {
        recipe.setName("Espresso");
        assertEquals("Espresso", recipe.getName());
    }

    // ---------------- EQUALS / HASHCODE (VERY IMPORTANT FOR COVERAGE) ----------------
    @Test
    @Order(14)
    void testEqualsHashCode() {
        Recipe r1 = new Recipe();
        Recipe r2 = new Recipe();

        r1.setName("Coffee");
        r2.setName("Coffee");

        assertTrue(r1.equals(r2));
        assertEquals(r1.hashCode(), r2.hashCode());
    }

    // ---------------- TOSTRING ----------------
    @Test
    @Order(15)
    void testToString() {
        recipe.setName("Mocha");

        assertEquals("Mocha", recipe.toString());
    }

    // ---------------- DISABLED ----------------
    @Test
    @Disabled("Bug: negative coffee should be rejected but not validated strongly")
    void disabledTest() throws Exception {
        recipe.setAmtCoffee("-5");
        assertEquals(-5, recipe.getAmtCoffee());
    }
}