import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LootBoxTest {

    @Test
    public void testInitialState() {
        LootBox box = new LootBox();
        assertEquals(0, box.getTotalOpens());
        assertEquals(0, box.getLegendaryCount());
    }

    @Test
    public void testOpenBoxReturnsValidReward() {
        // TODO: LootBox объект үүсгэж, openBox() методыг 200 удаа дуудна уу.
        // Буцаасан шагнал бүр "Энгийн сэлэм", "Ховор бамбай", эсвэл "Домогт титэм" гурвын нэг мөн эсэхийг,
        // "Домогт титэм" унасан тоо нь getLegendaryCount()-тэй тэнцүү эсэхийг,
        // мөн getTotalOpens() == 200 болсныг шалгана уу.
        LootBox box = new LootBox();
        int domogtTitem = 0;
        for(int i = 0; i < 200; ++i){
            String result = box.openBox();
            if(result.equals("Домогт титэм")){
                domogtTitem++;
            }
            assertTrue(result.equals("Энгийн сэлэм") || 
                result.equals("Ховор бамбай") || result.equals("Домогт титэм"));

        }
        assertEquals(domogtTitem, box.getLegendaryCount());
    }
}