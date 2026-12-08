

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
    public void personDescribesItself(){
        Person shoovdor = new Person("Shoovdor");
        assertEquals("Хүн: Shoovdor" , shoovdor.describe());
    }
    @Test
    public void studentExtendsTheDescription(){
        Student shoovdor = new Student("Shoovdor", "iCode");
        assertEquals("Хүн: Shoovdor, iCode", shoovdor.describe());
    }
    @Test
    public void studentInheritsName(){
        Student shoovdor = new Student("Shoovdor", "iCode");
        assertEquals("Shoovdor", shoovdor.getName());
    }
}