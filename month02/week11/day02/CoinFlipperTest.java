import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CoinFlipperTest {

    @Test
    public void testInitialCountsAreZero() {
        CoinFlipper coin = new CoinFlipper();
        assertEquals(0, coin.getHeadsCount());
        assertEquals(0, coin.getTailsCount());
    }

    @Test
    public void testFlipUpdatesCountsAndReturnsValidText() {
    CoinFlipper flipper = new CoinFlipper();
    for (int i = 0; i < 100; i++) {
        String result = flipper.flip();
        assertTrue(result.equals("Сүлд") || result.equals("Тоо"), 
                   "Буцаасан утга 'Сүлд' эсвэл 'Тоо' байх ёстой: " + result);
    }

    assertEquals(100, flipper.getHeadsCount() + flipper.getTailsCount());
}

    @Test
    public void testResetClearsCounters() {
    CoinFlipper flipper = new CoinFlipper();

    for (int i = 0; i < 10; i++) {
        flipper.flip();
    }

    flipper.reset();
    assertEquals(0, flipper.getHeadsCount());
    assertEquals(0, flipper.getTailsCount());
}

}