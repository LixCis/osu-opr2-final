import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class OrderAnalyzerTest {

    @Test
    void testGetMostSoldProduct() throws Exception {
        Customer c = new Customer("Jan", "jan@test.com");
        Product apple = new Product("Apple", 10.0);
        Product banana = new Product("Banana", 5.0);
        Order o1 = new Order(LocalDate.of(2025, 1, 1), c, List.of(new Item(apple, 5), new Item(banana, 3)));
        Order o2 = new Order(LocalDate.of(2025, 1, 2), c, List.of(new Item(apple, 4)));
        assertEquals("Apple", OrderAnalyzer.getMostSoldProduct(List.of(o1, o2)));
    }

    @Test
    void testGetTotalValue() throws Exception {
        Customer c = new Customer("Jan", "jan@test.com");
        Product apple = new Product("Apple", 10.0);
        Product banana = new Product("Banana", 5.0);
        Order o1 = new Order(LocalDate.of(2025, 1, 1), c, List.of(new Item(apple, 2)));
        Order o2 = new Order(LocalDate.of(2025, 1, 2), c, List.of(new Item(banana, 3)));
        assertEquals(35.0, OrderAnalyzer.getTotalValue(List.of(o1, o2)));
    }

    @Test
    void testGetAverageValue() throws Exception {
        Customer c = new Customer("Jan", "jan@test.com");
        Product apple = new Product("Apple", 10.0);
        Product banana = new Product("Banana", 5.0);
        Order o1 = new Order(LocalDate.of(2025, 1, 1), c, List.of(new Item(apple, 2)));
        Order o2 = new Order(LocalDate.of(2025, 1, 2), c, List.of(new Item(banana, 4)));
        assertEquals(20.0, OrderAnalyzer.getAverageValue(List.of(o1, o2)));
    }
}
