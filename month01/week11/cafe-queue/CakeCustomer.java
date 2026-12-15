
/**
 * Write a description of class CakeCustomer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CakeCustomer extends Customer
{
    /** customerName нэртэй, бялуу авах үйлчлүүлэгч. */
    public CakeCustomer(String customerName) {
        super(customerName);
    }

    /** Бялуу хурдан: 10 минут. */
    @Override
    public int getServiceMinutes() {
        return 10;
    }
}