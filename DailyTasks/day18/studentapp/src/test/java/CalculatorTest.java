
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void testAddition() {

        Calculator c = new Calculator();

        int result = c.add(10, 5);

        assertEquals(15, result);
    }
}
