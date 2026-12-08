import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PrinterTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PrinterTest
{
    @Test
    public void oneString() {
        Printer printer = new Printer();
        assertEquals("abc", printer.print("abc"));
    }

    @Test
    public void stringAndCount() {
        Printer printer = new Printer();
        assertEquals("hi!hi!hi!", printer.print("hi!", 3));
    }

    @Test
    public void intGoesToTheNumberVersion() {
        Printer printer = new Printer();
        assertEquals("<5>", printer.print(5));
    }

    @Test
    public void zeroTimesIsEmpty() {
        Printer printer = new Printer();
        assertEquals("", printer.print("hi", 0));
    }
}