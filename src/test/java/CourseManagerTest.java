import model.Course;
import model.CourseManager;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class CourseManagerTest {

    @Test
    public void testEmptyCourseManager() {
        CourseManager manager = new CourseManager();

        assertTrue(manager.getCourses().isEmpty());
    }

    @Test
    public void testAddCourse() {
        CourseManager manager = new CourseManager();
        Course course = new Course("CSC207", "Software Design", "Professor A", "IB120");

        assertTrue(manager.addCourse(course));
        assertEquals(1, manager.getCourses().size());
    }

    @Test
    public void testAddDuplicateCourse() {
        CourseManager manager = new CourseManager();
        Course course = new Course("CSC207", "Software Design", "Professor A", "IB120");

        assertTrue(manager.addCourse(course));
        assertFalse(manager.addCourse(course));
        assertEquals(1, manager.getCourses().size());
    }

    @Test
    public void testRemoveCourse() {
        CourseManager manager = new CourseManager();
        Course course = new Course("CSC207", "Software Design", "Professor A", "IB120");

        manager.addCourse(course);

        assertTrue(manager.removeCourse(course));
        assertTrue(manager.getCourses().isEmpty());
    }

    @Test
    public void testViewCourses() {
        CourseManager manager = new CourseManager();
        Course course1 = new Course("CSC207", "Software Design", "Professor A", "IB120");
        Course course2 = new Course("MAT202", "Discrete Mathematics", "Professor B", "MN220");

        manager.addCourse(course1);
        manager.addCourse(course2);

        List<Course> courses = manager.getCourses();

        assertEquals(2, courses.size());
        assertTrue(courses.contains(course1));
        assertTrue(courses.contains(course2));
    }

    @Test
    public void testViewCoursesIsUnmodifiable() {
        CourseManager manager = new CourseManager();
        Course course = new Course("CSC207", "Software Design", "Professor A", "IB120");

        manager.addCourse(course);

        List<Course> courses = manager.getCourses();

        assertThrows(UnsupportedOperationException.class,
                () -> courses.add(new Course("MAT202", "Discrete Mathematics", "Professor B", "MN220")));

        assertEquals(1, manager.getCourses().size());
    }
}
