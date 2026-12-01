import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class CourseRosterTest {
    @Test
    public void testFilterAndRemoveFailed() {
        CourseRoster roster = new CourseRoster();
        roster.addLearner(new Learner("Ану", 85));
        roster.addLearner(new Learner("Болд", 45));
        roster.addLearner(new Learner("Сараа", 60));
        ArrayList<Learner> passed = roster.getPassedLearners();
        assertEquals(2, passed.size());
        roster.removeFailedLearners();
        assertEquals(2, roster.getPassedLearners().size());
    }

    @Test
    public void testConsecutiveFailedLearnersRemoved() {

        CourseRoster roster = new CourseRoster();
        roster.addLearner(new Learner("Дорж", 30));
        roster.addLearner(new Learner("Тэмүүлэн", 40));
        roster.addLearner(new Learner("Номин", 95));
        roster.removeFailedLearners();
        ArrayList<Learner> remaining = roster.getPassedLearners();
        assertEquals(1, remaining.size());
        assertEquals("Номин", remaining.get(0).getName());
    }
}