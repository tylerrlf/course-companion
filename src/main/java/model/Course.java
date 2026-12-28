package model;

import java.util.ArrayList;
import static java.lang.Math.round;

public class Course {
    /**
     * Course object for a CourseCompanion.
     */
    private String courseCode;
    private String courseName;
    private String professor;
    private String room;
    private ArrayList<Assessment> assessments;

    /**
     *
     * @param courseCode - Course code
     * @param courseName - Name of the course
     * @param professor - Professor teaching the course
     * @param room - Room the lecture is taught in.
     */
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

    /**
     * Adds assessment to a course if not already added.
     * @param a The assessment to be added
     * @return whether added successfully
     */
    public boolean addAssessment(Assessment a){
        if (assessments.contains(a)){
            return false;
        }
        double totalWeight = 0.0;
        for (Assessment x: assessments){
            totalWeight += x.getWeight();
        }
        double newWeight = totalWeight + a.getWeight();
        if (0 <= newWeight && newWeight <= 100){
            assessments.add(a);
            return true;
        }
        return false;
    }

    public boolean removeAssessment(Assessment a){
        return assessments.remove(a);
    }

    /**
     * Calculates current grade with respect to their weights, ensuring calculating using only assignments with
     * a grade.
     * @return the current grade
     */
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

    /**
     * Helper method to calculate total weight from graded assessments.
     * @return total weight of graded assessments
     */
    private double calculateCompletedWeight(){
        double total = 0.0;
        for (int i = 0; i < assessments.size(); i++){
            Double grade = assessments.get(i).getGrade();
            if (grade != null){
                total += assessments.get(i).getWeight();
                }
            }
        return total;
    }

    /**
     * Calculates the required grade on remaining assignments to reach a certain goal grade.
     * Raises error if no assignments completed or all assignments completed.
     * @param goal goal grade
     * @return required grade of ungraded assignments
     */
    public double gradeForGoal(Double goal){
        if (goal == null || 0 > goal || goal > 100){
            throw new IllegalArgumentException("Cannot calculate required grade.");
        }
        double currentGrade = this.calculateCurrentGrade();
        double totalWeight = this.calculateCompletedWeight();
        if (totalWeight == 0 || totalWeight == 100) {
            throw new IllegalStateException("Cannot calculate required grade.");
        }
        double requiredGrade = (goal - (currentGrade * (totalWeight/100)))/((100 - totalWeight)/100);
        if (requiredGrade > 100){
            throw new IllegalStateException("Grade: " + requiredGrade + " is unreachable");
        }
        return requiredGrade;
    }
}
