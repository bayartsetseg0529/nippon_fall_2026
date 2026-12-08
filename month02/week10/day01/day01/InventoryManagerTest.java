

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class InventoryManagerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class InventoryManagerTest
{
    @Test
    public void testAddAndCheckStockQuantity()
    {
        InventoryManager inv = new InventoryManager();
        inv.restockItem("Дэвтэр", 10);
        inv.restockItem("Дэвтэр", 5);
        assertEquals(15, inv.checkStock("Дэвтэр"));
        assertEquals(0, inv.checkStock("Байхгүй бараа"));
    }
    @Test
    public void testsellItemSuccess()
    {
        InventoryManager inv = new InventoryManager();
        inv.restockItem("Үзэг", 6);
        assertTrue(inv.sellItem("Үзэг", 7));
        assertEquals(5, inv.checkStock("Үзэг"));
    }

    @Test
    public void testSellItemFailsWhenInsufficientStock()
    {
        InventoryManager inv = new InventoryManager();
        inv.restockItem("Бал", 5);
        assertFalse(inv.sellItem("Бал", 8));
        assertEquals(5, inv.checkStock("Бал"));
    }

    
    
}