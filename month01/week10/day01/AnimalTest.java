

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class AnimalTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class AnimalTest
{
    @Test
    public void testAnimalNameSound(){
        Animal animal = new Animal("Lion");
        assertEquals("Lion", animal.getName());
        assertEquals(". . .", animal.sound());
    }
    @Test
    public void testDogNameSound(){
        Dog banhar = new Dog("Banhar");
        assertEquals("Banhar", banhar.getName());
        assertEquals("Woff, Woff", banhar.sound());
    }
    @Test
    public void testCatNameSound(){
        Cat muur = new Cat("Muur");
        assertEquals("Muur", muur.getName());
        assertEquals("Meow, Meow", muur.sound());
    }
    @Test
    public void testCowNameSound(){
        Cow uher = new Cow("Uher");
        assertEquals("Uher", uher.getName());
        assertEquals("Moo, Moo", uher.sound());
    }
}