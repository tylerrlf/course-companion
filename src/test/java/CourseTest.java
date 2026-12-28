import model.Assessment;
import model.Course;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    /**
     * Tests that calculating current grade without assignments returns a 0.0
     */
    @Test
    public void testEmptyCourseGrade() {
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");

        assertEquals(0.0, course.calculateCurrentGrade());
    }

    /**
     * Tests that assignments without a grade are not included in the current grade.
     */
    @Test
    public void testIgnoresUngradedAssessment() {
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");

        Assessment a1 = new Assessment("Midterm", 30.0, 80.0, null);
        Assessment a2 = new Assessment("Assignment", 20.0, 90.0, null);
        Assessment a3 = new Assessment("Exam",50.0, null);

        course.addAssessment(a1);
        course.addAssessment(a2);
        course.addAssessment(a3);

        assertEquals(84.0, course.calculateCurrentGrade());
    }

    /**
     * Tests the GradeForGoal method returns correct value.
     */
    @Test
    public void testGradeForGoal(){
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");

        Assessment a1 = new Assessment("Midterm", 30.0, 80.0, null);
        Assessment a2 = new Assessment("Assignment", 20.0, 90.0, null);
        Assessment a3 = new Assessment("Exam",50.0, null);

        course.addAssessment(a1);
        course.addAssessment(a2);
        course.addAssessment(a3);

        assertEquals(76.0, course.gradeForGoal(80.0));
    }

    @Test
    public void testGradeForGoalWithNoCompletedAssessments(){
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");
        Assessment a1 = new Assessment("TT1",50.0, null);
        course.addAssessment(a1);

        assertThrows(IllegalStateException.class, () -> course.gradeForGoal(100.0));

    }
    @Test
    public void testGradeForGoalWithAllAssessmentsCompleted(){
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");
        Assessment a1 = new Assessment("TT1",50.0, 40.0,null);
        Assessment a2 = new Assessment("TT1",50.0, 70.0, null);
        course.addAssessment(a1);
        course.addAssessment(a2);

        assertThrows(IllegalStateException.class, () -> course.gradeForGoal(100.0));
    }
    @Test
    public void testGradeForGoalWithInvalidGoal(){
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");
        Assessment a1 = new Assessment("TT1",50.0, 40.0,null);
        Assessment a2 = new Assessment("TT1",50.0, 70.0, null);
        course.addAssessment(a1);
        course.addAssessment(a2);

        assertThrows(IllegalArgumentException.class, () -> course.gradeForGoal(150.0));
    }

    @Test
    public void testGradeForGoalUnreachable(){
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");
        Assessment a1 = new Assessment("TT1",80.0, 40.0,null);
        course.addAssessment(a1);

        assertThrows(IllegalStateException.class, () -> course.gradeForGoal(95.0));
    }
    @Test
    public void testAddAssessmentWithinWeightLimit(){
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");
        Assessment a1 = new Assessment("TT1",80.0, 40.0,null);

        assertTrue(course.addAssessment(a1));
    }
    @Test
    public void testAddAssessmentExceedsWeightLimit(){
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");
        Assessment a1 = new Assessment("TT1",90.0, 40.0,null);
        Assessment a2 = new Assessment("TT2",50.0, 40.0,null);
        course.addAssessment(a1);

        assertFalse(course.addAssessment(a2));
    }

    @Test
    public void testRemoveExistingAssessment(){
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");
        Assessment a1 = new Assessment("TT1",90.0, 40.0,null);
        course.addAssessment(a1);
        assertTrue(course.removeAssessment(a1));
    }

    @Test
    public void testRemoveNonexistentAssessment(){
        Course course = new Course("CSC207", "Software Design", "Professor", "IB100");
        Assessment a1 = new Assessment("TT1",90.0, 40.0,null);
        assertFalse(course.removeAssessment(a1));
    }
}