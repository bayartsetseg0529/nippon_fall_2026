

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PhoneBookTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PhoneBookTest {

    @Test
    public void testSaveAndLookupContact() {
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Сарнай", "9911-0000");
        assertEquals("9911-0000", pb.lookupNumber("Сарнай"));
        assertEquals(1, pb.getTotalContacts());
    }

    @Test
    public void testOverwriteExistingContact() {
       
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Сарнай", "9911-0000");
        pb.saveContact("Сарнай", "8811-2222");
        assertEquals("8811-2222", pb.lookupNumber("Сарнай"));
        assertEquals(1, pb.getTotalContacts());
    }

    @Test
    public void testMissingContactReturnsMessage() {
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Сарнай", "9911-0000");
        pb.saveContact("Сарнай", "8811-2222");
        assertEquals("8811-2222", pb.lookupNumber("Сарнай"));
        assertEquals(1, pb.getTotalContacts());
        assertEquals("Contact not found", pb.lookupNumber("Bayraa "));
    }
}