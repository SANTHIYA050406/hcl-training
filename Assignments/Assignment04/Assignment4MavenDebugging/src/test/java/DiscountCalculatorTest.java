
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountCalculatorTest {

    @Test
    void testDiscount() {
        DiscountCalculator calculator =
                new DiscountCalculator();

        assertEquals(100,
                calculator.calculateDiscount(1000));
    }

    @Test
    void testNoDiscount() {
        DiscountCalculator calculator =
                new DiscountCalculator();

        assertEquals(0,
                calculator.calculateDiscount(500));
    }
}
