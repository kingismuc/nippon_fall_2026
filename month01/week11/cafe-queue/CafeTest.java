import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Cafe-ийн тест: нийт минут ба дараалал.
 */
public class CafeTest {
    private Cafe cafe;

    @BeforeEach
    public void setUp() {
        cafe = new Cafe();
    }

    @Test
    public void emptyCafeTotalIsZero() {
        assertEquals(0, cafe.totalMinutes());
    }

    @Test
    public void totalAddsEveryKind() {
        cafe.join(new TeaCustomer("Сараа"));
        cafe.join(new CoffeeCustomer("Бат"));
        cafe.join(new Customer("Номин"));
        assertEquals(6, cafe.totalMinutes());
    }

    @Test
    public void firstInIsFirstServed() {
        cafe.join(new TeaCustomer("Сараа"));
        cafe.join(new CoffeeCustomer("Бат"));
        assertEquals("Сараа", cafe.serveNext().getName());
        assertEquals("Бат", cafe.serveNext().getName());
        assertEquals(0, cafe.getLineLength());
    }

    @Test
    public void serveEmptyIsNull() {
        assertNull(cafe.serveNext());
    }
    @Test
    public void testCakeCustomer(){
        cafe.join(new CakeCustomer("Сараа"));
        cafe.join(new CakeCustomer("Бат"));
        assertEquals(20, cafe.totalMinutes());
    }
}
