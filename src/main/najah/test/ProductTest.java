package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import main.najah.code.Product;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Product Tests")
public class ProductTest {

    Product product;

    @BeforeEach
    void setUp() {
        product = new Product("Laptop", 1000);
        System.out.println("setup complete");
    }

    @AfterEach
    void tearDown() {
        System.out.println("test finished");
    }


    @Test
    @Order(1)
    @DisplayName("Test product creation - VALID TEST")
    void testProductCreation() {
        assertEquals("Laptop", product.getName());
        assertEquals(1000, product.getPrice());
    }


    @Test
    @Order(2)
    @DisplayName("Test negative price throws exception - INVALID TEST")
    void testNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Product("Phone", -100);
        });
    }

 
    @Test
    @Order(3)
    @DisplayName("Test valid discount")
    void testValidDiscount() {
        product.applyDiscount(20);

        assertEquals(20, product.getDiscount());
        assertEquals(800, product.getFinalPrice());
    }


    @Test
    @Order(4)
    @DisplayName("Test invalid discount")
    void testInvalidDiscount() {
        assertThrows(IllegalArgumentException.class, () -> {
            product.applyDiscount(70);
        });
    }

  
    @ParameterizedTest
    @ValueSource(doubles = {0, 10, 20, 30, 40, 50})
    @Order(5)
    @DisplayName("Test multiple discount values")
    void testMultipleDiscounts(double discount) {
        Product p = new Product("Book", 200);
        p.applyDiscount(discount);

        assertTrue(p.getFinalPrice() <= 200);
        assertTrue(p.getFinalPrice() >= 100);
    }


    @Test
    @Order(6)
    @Timeout(1)
    @DisplayName("Test apply discount within time limit")
    void testTimeout() {
        assertDoesNotThrow(() -> {
            product.applyDiscount(10);
        });
    }


    @Test
    @Disabled("Feature not implemented yet")
    @Order(7)
    @DisplayName("Disabled test example")
    void testDisabled() {
        fail("Not implemented yet");
    }
}