package uk.ac.westminster.products_api.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    @Test
    void shouldUpdatePriceWhenValid() {
        DigitalProduct ebook =
                new DigitalProduct(1L, "E-book", 9.99, "/dl/1");

        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        DigitalProduct ebook =
                new DigitalProduct(1L, "E-book", 9.99, "/dl/1");

        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    @Test
    void shouldApplyValidDiscount() {
        DigitalProduct ebook =
                new DigitalProduct(1L, "E-book", 100.0, "/dl/1");

        ebook.applyDiscount(0.10);

        assertEquals(90.0, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptZeroDiscount() {
        DigitalProduct ebook =
                new DigitalProduct(1L, "E-book", 100.0, "/dl/1");

        ebook.applyDiscount(0);

        assertEquals(100.0, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptFullDiscount() {
        DigitalProduct ebook =
                new DigitalProduct(1L, "E-book", 100.0, "/dl/1");

        ebook.applyDiscount(1.0);

        assertEquals(0.0, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativeDiscount() {
        DigitalProduct ebook =
                new DigitalProduct(1L, "E-book", 100.0, "/dl/1");

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectDiscountAbove100() {
        DigitalProduct ebook =
                new DigitalProduct(1L, "E-book", 100.0, "/dl/1");

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(1.01));
    }
}