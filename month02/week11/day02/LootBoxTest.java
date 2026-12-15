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
        LootBox box = new LootBox();
        int manualLegandary = 0;
    for (int i = 0; i < 200; i++) {
        String reward = box.openBox();
        assertNotNull(reward);
        assertTrue(
                reward.equals("Энгийн сэлэм") || 
                reward.equals("Ховор бамбай") || 
                reward.equals("Домогт титэм")
                );
        if (reward.equals("Домогт титэм")) {
            manualLegandary++;
        }
    }

    // Тоолууруудын утгыг шалгана
    assertEquals(200, box.getTotalOpens());
    assertEquals(manualLegandary, box.getLegendaryCount());
        // TODO: LootBox объект үүсгэж, openBox() методыг 200 удаа дуудна уу.
        // Буцаасан шагнал бүр "Энгийн сэлэм", "Ховор бамбай", эсвэл "Домогт титэм" гурвын нэг мөн эсэхийг,
        // "Домогт титэм" унасан тоо нь getLegendaryCount()-тэй тэнцүү эсэхийг,
        // мөн getTotalOpens() == 200 болсныг шалгана уу.
    }
}