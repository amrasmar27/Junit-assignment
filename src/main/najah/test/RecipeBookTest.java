package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import main.najah.code.RecipeBook;
import main.najah.code.Recipe;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("RecipeBook Tests")
class RecipeBookTest {

    RecipeBook book;
    Recipe r1;

    @BeforeEach
    void setUp() {
        book = new RecipeBook();
        r1 = new Recipe();
        r1.setName("Coffee");
    }

    @Test
    @Order(1)
    @DisplayName("Add recipe successfully")
    void testAddRecipe() {
        boolean result = book.addRecipe(r1);

        assertTrue(result);
        assertEquals("Coffee", book.getRecipes()[0].getName());
    }


    @Test
    @Order(2)
    @DisplayName("Delete recipe successfully")
    void testDeleteRecipe() {
        book.addRecipe(r1);

        String deleted = book.deleteRecipe(0);

        assertEquals("Coffee", deleted);
        assertEquals("", book.getRecipes()[0].getName());
    }


    @Test
    @Order(3)
    @DisplayName("Edit recipe successfully")
    void testEditRecipe() {
        book.addRecipe(r1);

        Recipe newRecipe = new Recipe();
        newRecipe.setName("Tea");

        String oldName = book.editRecipe(0, newRecipe);

        assertEquals("Coffee", oldName);
        assertEquals(newRecipe, book.getRecipes()[0]);
    }

  
    @Test
    @Order(4)
    @DisplayName("Get recipes array")
    void testGetRecipes() {
        assertNotNull(book.getRecipes());
        assertEquals(4, book.getRecipes().length);
    }

    @Test
    @Order(5)
    @DisplayName("Delete empty slot returns null")
    void testDeleteInvalid() {
        String result = book.deleteRecipe(0);

        assertNull(result);
    }


    @Test
    @Order(6)
    @Timeout(1)
    void testTimeout() {
        assertDoesNotThrow(() -> {
            book.addRecipe(r1);
        });
    }
}