

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class WaitingLineTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class WaitingLineTest
{
    @Test
    public void joinIsValid(){
        WaitingLine wl = new WaitingLine(5);
        assertFalse(wl.join(null));
        wl.join("Shoovdor");
        assertEquals(1, wl.getWaitingCount());
    }
    @Test
    public void serveNextTest(){
        WaitingLine wl = new WaitingLine(5);
        assertNull(wl.serveNext());
        wl.join("Shoovdor");
        wl.join("Khangaihuu");
        assertEquals("Shoovdor" , wl.serveNext());
        assertEquals("Khangaihuu" , wl.serveNext());
    }
}