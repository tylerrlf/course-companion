import model.Assessment;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AssessmentTest {

    @Test
    public void testConstructorRejectsNegativeGrade() {
        assertThrows(IllegalArgumentException.class,
                () -> new Assessment("Midterm", 30.0, -5.0, null));
    }

    @Test
    public void testConstructorRejectsGradeAbove100() {
        assertThrows(IllegalArgumentException.class,
                () -> new Assessment("Midterm", 30.0, 105.0, null));
    }

    @Test
    public void testConstructorAllowsNullGrade() {
        Assessment assessment = new Assessment("Exam", 50.0, null);
        assertNull(assessment.getGrade());
    }

    @Test
    public void testSetGradeRejectsInvalidGrade() {
        Assessment assessment = new Assessment("Midterm", 30.0, null);

        assertThrows(IllegalArgumentException.class,
                () -> assessment.setGrade(-10.0));

        assertThrows(IllegalArgumentException.class,
                () -> assessment.setGrade(110.0));
    }

    @Test
    public void testSetGradeAcceptsValidGrade() {
        Assessment assessment = new Assessment("Midterm", 30.0, null);
        assessment.setGrade(85.0);

        assertEquals(85.0, assessment.getGrade());
    }
}
