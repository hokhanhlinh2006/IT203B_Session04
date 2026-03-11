import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordEvaluatorTest {

    private PasswordEvaluator evaluator;

    @BeforeEach
    void setUp() {
        evaluator = new PasswordEvaluator();
    }

    @Test
    void TC01_shouldReturnStrongPassword() {

        String result = evaluator.evaluatePasswordStrength("Abc123!@");

        assertEquals("Mạnh", result);
    }

    @Test
    void TC02_TC03_TC04_TC05_shouldReturnMediumPassword() {

        assertAll(
                () -> assertEquals("Trung bình", evaluator.evaluatePasswordStrength("abc123!@")),
                () -> assertEquals("Trung bình", evaluator.evaluatePasswordStrength("ABC123!@")),
                () -> assertEquals("Trung bình", evaluator.evaluatePasswordStrength("Abcdef!@")),
                () -> assertEquals("Trung bình", evaluator.evaluatePasswordStrength("Abc12345"))
        );
    }

    @Test
    void TC06_TC07_TC08_shouldReturnWeakPassword() {

        assertAll(
                () -> assertEquals("Yếu", evaluator.evaluatePasswordStrength("Ab1!")),
                () -> assertEquals("Yếu", evaluator.evaluatePasswordStrength("password")),
                () -> assertEquals("Yếu", evaluator.evaluatePasswordStrength("ABC12345"))
        );
    }
}