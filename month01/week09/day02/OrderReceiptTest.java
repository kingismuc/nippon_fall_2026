

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class OrderReceiptTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class OrderReceiptTest
{
    @Test
    public void OrderItemforTsuivan(){
        OrderReceipt list = new OrderReceipt();
        list.addItem(new OrderItem("Хэрчсэн гурил", "Хоол хүнс", 3500));
        list.addItem(new OrderItem("Үхрийн мах", "Хоол хүнс", 15000));
        list.addItem(new OrderItem("Тос", "Хоол хүнс", 12000));
        list.addItem(new OrderItem("Ногоо", "Хоол хүнс", 10000));
        assertEquals(40500, list.getCategoryTotal("Хоол хүнс"));
    }
}