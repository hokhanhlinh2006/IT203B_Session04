import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserValidatorTest {

    @Test
    void TC01_shouldReturnTrue_whenUsernameValid() {

        // Arrange
        UserValidator validator = new UserValidator();
        String username = "user123";

        // Act
        boolean result = validator.isValidUsername(username);

        // Assert
        assertTrue(result);
    }

    @Test
    void TC02_shouldReturnFalse_whenUsernameTooShort() {

        // Arrange
        UserValidator validator = new UserValidator();
        String username = "abc";

        // Act
        boolean result = validator.isValidUsername(username);

        // Assert
        assertFalse(result);
    }

    @Test
    void TC03_shouldReturnFalse_whenUsernameContainsSpace() {

        // Arrange
        UserValidator validator = new UserValidator();
        String username = "user name";

        // Act
        boolean result = validator.isValidUsername(username);

        // Assert
        assertFalse(result);
    }
}