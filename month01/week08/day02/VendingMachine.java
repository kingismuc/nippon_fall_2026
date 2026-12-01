/**
 * Нэг төрлийн ундаа зардаг автомат машины класс.
 *
 * @author Khangaikhuu
 */
public class VendingMachine {
    private int stock;
    private double itemPrice;
    private double insertedMoney;
    public VendingMachine(int initialStock, double price) {
        // TODO 1: initialStock >= 0 бол stock = initialStock (үгүй бол 0).
        // price > 0 бол itemPrice = price (үгүй бол 1.0).
        // insertedMoney = 0.0.
        if(initialStock >= 0){
            stock = initialStock;
        }
        else{
            stock = 0;
        }
        if(price > 0){
            itemPrice = price;
        }
        else{
            itemPrice = 1;
        }
        insertedMoney = 0;
    }
    // TODO 2: getStock (() -> int), getInsertedMoney (() -> double) бичнэ
    //үү
    public int getStock(){
        return stock;
    }
    public double getInsertedMoney(){
        return insertedMoney;
    }
    // TODO 3: insertCoin гэдэг нэртэй method бичнэ үү
    // double -> void (amount > 0 бол insertedMoney дээр нэмнэ)
    public void insertCoin(double amount){
        if(amount > 0){
            insertedMoney += amount;
        }
    }
    // TODO 4: buyItem гэдэг нэртэй method бичнэ үү
    // () -> double
    // Хэрэв stock > 0 БА insertedMoney >= itemPrice бол:
    // 1) stock-ийг 1-ээр хасна
    // 2) хариулт мөнгийг (insertedMoney - itemPrice) тооцоолно
    // 3) insertedMoney-г 0.0 болгоно
    // 4) хариулт мөнгийг буцаана.
    // Нөхцөл хангахгүй бол -1.0 буцаана (insertedMoney хэвээр үлдэнэ).
    public double buyItem(){
        double temp;
        if(stock > 0 && insertedMoney >= itemPrice){
            stock -= 1;
            temp = insertedMoney - itemPrice;
            insertedMoney =0;
            return temp;
        }
        else{
            return -1.0;
        }
    }
}