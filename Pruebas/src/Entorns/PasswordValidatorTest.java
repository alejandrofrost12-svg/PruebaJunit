package Entorns;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordValidatorTest {

    @Test
    void nullPasswordShouldBeInvalid() {
        PasswordValidator validator = new PasswordValidator(); // 1. Crear objeto
        boolean result = validator.isValid(null);              // 2. Llamar isValid
        assertFalse(result);                                   // 3. Comprobar
    }

    @Test
    void shortPasswordShouldBeInvalid() {
        PasswordValidator validator = new PasswordValidator();
        boolean result = validator.isValid("abc123");          // menos de 8 chars
        assertFalse(result);
    }

    @Test
    void passwordWithoutNumbersShouldBeInvalid() {
        PasswordValidator validator = new PasswordValidator();
        boolean result = validator.isValid("abcdefgh");        // sin números
        assertFalse(result);
    }

    @Test
    void validPasswordShouldReturnTrue() {
        PasswordValidator validator = new PasswordValidator();
        boolean result = validator.isValid("abcde123");        // 8+ chars y con número
        assertTrue(result);
    }
}