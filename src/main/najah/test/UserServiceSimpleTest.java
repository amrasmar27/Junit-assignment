package main.najah.test;

import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import main.najah.code.UserService;
@Execution(ExecutionMode.CONCURRENT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("UserService Tests")
class UserServiceSimpleTest {

    UserService service;

    @BeforeEach
    void setUp() {
        service = new UserService();
        System.out.println("setup complete");
    }

    @AfterEach
    void tearDown() {
        System.out.println("test finished");
    }

    @Test
    @Order(1)
    @DisplayName("Test valid email")
    void testValidEmail() {
        assertTrue(service.isValidEmail("test@gmail.com"));
    }

    @Test
    @Order(2)
    @DisplayName("Test invalid email")
    void testInvalidEmail() {
        assertFalse(service.isValidEmail("invalidEmail"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "a@b.com",
            "user@test.com",
            "x@y.z"
    })
    @Order(3)
    @DisplayName("Test multiple valid emails")
    void testMultipleValidEmails(String email) {
        assertTrue(service.isValidEmail(email));
    }

    @Test
    @Order(4)
    @DisplayName("Test authentication success")
    void testAuthSuccess() {
        assertTrue(service.authenticate("admin", "1234"));
    }

    @Test
    @Order(5)
    @DisplayName("Test authentication failure")
    void testAuthFail() {
        assertFalse(service.authenticate("user", "wrong"));
    }

    @Test
    @Order(6)
    @Timeout(1)
    @DisplayName("Test auth within time limit")
    void testTimeout() {
        assertDoesNotThrow(() -> {
            service.authenticate("admin", "1234");
        });
    }

    @Test
    @Disabled("Feature not implemented: password encryption")
    @Order(7)
    @DisplayName("Disabled encryption test")
    void testDisabled() {
        fail("Not implemented yet");
    }
}