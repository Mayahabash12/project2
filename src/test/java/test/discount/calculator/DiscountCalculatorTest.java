package test.discount.calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiscountCalculatorTest {



    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    void testInfeasibleCombination_ThrowsIllegalArgumentException() {

        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateDiscount("NEW", 10, true);
        }, "Must throw exception for the constrained NEW and 10+ orders combination.");
    }

    @Test
    void testScenario_New_LowOrders_Subscribed() {
        assertEquals(7, calculator.calculateDiscount("NEW", 5, true));
    }

    @Test
    void testScenario_New_LowOrders_NotSubscribed() {
        assertEquals(5, calculator.calculateDiscount("NEW", 0, false));
    }

    @Test
    void testScenario_Regular_LowOrders_Subscribed() {
        assertEquals(10, calculator.calculateDiscount("REGULAR", 9, true));
    }

    @Test
    void testScenario_Regular_HighOrders_NotSubscribed() {
        assertEquals(13, calculator.calculateDiscount("REGULAR", 15, false));
    }


    @Test
    void testScenario_Premium_LowOrders_NotSubscribed() {
        assertEquals(10, calculator.calculateDiscount("PREMIUM", 1, false));
    }

    @Test
    void testScenario_Premium_HighOrders_Subscribed_MaxCap() {
        assertEquals(15, calculator.calculateDiscount("PREMIUM", 10, true),
                "Discount must not exceed 15%.");
    }
}