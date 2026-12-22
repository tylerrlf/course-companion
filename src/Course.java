import java.util.ArrayList;
import static java.lang.Math.round;

public class Course {
    private String courseCode;
    private String courseName;
    private String professor;
    private String room;
    private ArrayList<Assessment> assessments;

    public Course(String courseCode, String courseName, String professor, String room) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.professor = professor;
        this.room = room;
        this.assessments = new ArrayList<>();
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getProfessor() {
        return professor;
    }

    public String getRoom() {
        return room;
    }

    public boolean addAssessment(Assessment a){
        if (assessments.contains(a)){
            return false;
        }
        assessments.add(a);
        return true;
    }

    public boolean removeAssessment(Assessment a){
        return assessments.remove(a);
    }

    public double calculateCurrentGrade(){
        if (assessments.isEmpty()){
            return 0;
        }
        double weightSum = 0;
        double total = 0;
        for (int i = 0; i < assessments.size(); i++){
            double weight = assessments.get(i).getWeight();
            Double grade = assessments.get(i).getGrade();
            if (grade != null){
                total += weight * grade;
                weightSum += weight;
            }
        }
        if (weightSum == 0){
            return 0;
        }
        return (double) (round(total / weightSum * 10))/10;
    }
}
