package model;

import java.util.ArrayList;
import java.util.List;

public class CourseManager {
    private final ArrayList<Course> courses;

    public CourseManager() {
        this.courses = new ArrayList<>();
    }

    public boolean addCourse(Course c){
        for (Course course: courses){
            if (course.getCourseCode().equals(c.getCourseCode())){
                return false;
            }
        }
        courses.add(c);
        return true;
    }

    public boolean removeCourse(Course c){
        return courses.remove(c);
    }

    public List<Course> getCourses(){
        return List.copyOf(courses);
    }

}
