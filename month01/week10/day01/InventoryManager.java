import java.util.HashMap;
/**
 * Write a description of class InventoryManager here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class InventoryManager
{
    private HashMap<String, Integer> stock;
    
    public InventoryManager(){
        stock = new HashMap<>();
    }
    public void restockItem(String itemName, int quantity){
        if(itemName != null && quantity > 0){
            int remaining = stock.getOrDefault(itemName, 0);
            stock.put(itemName, remaining + quantity);
        }
    }
    public boolean sellItem(String itemName, int quantity){
        
        int remaining = stock.getOrDefault(itemName, 0);
        if(quantity > 0 && quantity <= remaining){
            stock.put(itemName, remaining - quantity);
            return true;
        }
        return false;
    }
    public int checkStock(String itemName){
        int remaining = stock.getOrDefault(itemName, 0);
        return remaining;
    }
}