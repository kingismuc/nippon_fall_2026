import java.util.Random;

public class LootBox {
    private Random rand;
    private int legendaryCount;
    private int totalOpens;

    public LootBox() {
        // TODO 1: rand болон тоолууруудыг эхлүүлнэ үү
        rand = new Random();
        legendaryCount = 0;
        totalOpens = 0;
    }

    public String openBox() {
        // TODO 2: totalOpens-ийг нэмэгдүүлж, rand.nextDouble() ашиглан
        // 60% "Энгийн сэлэм", 30% "Ховор бамбай", 10% "Домогт титэм" буцаана уу
        if(rand.nextDouble() < 0.10){
            legendaryCount++;
            totalOpens++;
            return "Домогт титэм";
        }
        else if(rand.nextDouble() < 0.30){
            totalOpens++;
            return "Ховор бамбай";
        }
        else{
            totalOpens++;
            return "Энгийн сэлэм";
        }
    }

    public int getLegendaryCount() {
        return legendaryCount;
    }

    public int getTotalOpens() {
        return totalOpens;
    }
}