package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.model.DigitalProduct;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private DigitalProduct ebook;

    @BeforeEach
    void setUp() {
        // Fresh e-book priced 9.99 for every test, so tests cannot affect each other.
        ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    }

    // ---------- Activity 1: the price rule ----------

    @Test
    void shouldUpdatePriceWhenValid() {
        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    // ---------- Activity 4: the discount rule (0 to 0.20 accepted) ----------

    @Test
    void shouldApplyDiscountWhenRateIsOrdinary() {
        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptDiscountWhenRateIsExactlyZero() {
        ebook.applyDiscount(0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptDiscountWhenRateIsExactlyTwentyPercent() {
        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectDiscountWhenRateIsJustBelowZero() {
        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectDiscountWhenRateIsJustAboveTwentyPercent() {
        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));
    }

    @Test
    void shouldKeepOriginalPriceWhenDiscountIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}
