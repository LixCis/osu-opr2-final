import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidatorTest {

    @Test
    void testNegativePrice() {
        assertThrows(NegativeValueException.class, () -> new Product("Apple", -5.0));
    }

    @Test
    void testNegativeQuantity() throws Exception {
        Product apple = new Product("Apple", 5.0);
        assertThrows(NegativeValueException.class, () -> new Item(apple, -1));
    }

    @Test
    void testZeroQuantity() throws Exception {
        Product apple = new Product("Apple", 5.0);
        assertThrows(NegativeValueException.class, () -> new Item(apple, 0));
    }

    @Test
    void testEmptyProductName() {
        assertThrows(EmptyValueException.class, () -> new Product("", 5.0));
    }

    @Test
    void testShortProductName() {
        assertThrows(ShortProductNameException.class, () -> new Product("AB", 5.0));
    }

    @Test
    void testNullProductInItem() {
        assertThrows(EmptyValueException.class, () -> new Item(null, 1));
    }

    @Test
    void testEmptyEmail() {
        assertThrows(EmptyValueException.class, () -> new Customer("Jan", ""));
    }

    @Test
    void testEmptyCustomerName() {
        assertThrows(EmptyValueException.class, () -> new Customer("", "jan@test.com"));
    }

    @Test
    void testEmailWithoutAt() {
        assertThrows(InvalidEmailException.class, () -> new Customer("Jan", "jantest.com"));
    }

    @Test
    void testEmailInvalidTld() {
        assertThrows(InvalidEmailException.class, () -> new Customer("Jan", "jan@test.org"));
    }

    @Test
    void testValidEmailCom() {
        assertDoesNotThrow(() -> new Customer("Jan", "jan@test.com"));
    }

    @Test
    void testValidEmailCz() {
        assertDoesNotThrow(() -> new Customer("Jan", "jan@test.cz"));
    }
}
