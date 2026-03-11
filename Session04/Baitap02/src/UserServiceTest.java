import org.testng.annotations.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    @Test
    void TC01_shouldReturnTrue_whenAgeIs18() {

        // Arrange
        UserService service = new UserService();

        // Act
        boolean result = service.checkRegistrationAge(18);

        // Assert
        assertEquals(true, result);
    }

    @Test
    void TC02_shouldReturnFalse_whenAgeIs17() {

        // Arrange
        UserService service = new UserService();

        // Act
        boolean result = service.checkRegistrationAge(17);

        // Assert
        assertEquals(false, result);
    }

    @Test
    void TC03_shouldThrowException_whenAgeIsNegative() {

        // Arrange
        UserService service = new UserService();

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            service.checkRegistrationAge(-1);
        });
    }
}