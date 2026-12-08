

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PersonTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PersonTest
{
    @Test
    public void personDescribesItself()
    {
        Person p = new Person("bayraa");
        assertEquals("Хүн: bayraa", p.describe());
    }

    @Test
    public void studentExtendsTheDescription(){
    Student s = new Student("bayraa", "iCode Academy");
        assertEquals("Хүн: bayraa , iCode Academy", s.describe());
    }
    @Test
    public void StudentInteritsName(){
    Student s = new Student("bayraa", "iCode Academy");
        assertEquals("bayraa" , s.getName());
    
    }
}
  
