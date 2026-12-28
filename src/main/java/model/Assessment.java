package model;

import java.util.Date;

public class Assessment {
    /**
     * Represents an assessment object.
     */
    private String name;
    private double weight;
    private Double grade;
    private Date dueDate;

    /**
     * Initializes an assessment object without a grade.
     *
     * @param name    name of assessment
     * @param weight  weight of assessment
     * @param dueDate date the assessment is due
     */
    public Assessment(String name, double weight, Date dueDate) {
        this.name = name;
        if (0 > weight || weight > 100) {
            throw new IllegalArgumentException("Weight must be between 0 and 100.");
        }
        this.weight = weight;
        this.grade = null;
        this.dueDate = dueDate;
    }

    /**
     * Initializes an assessment object with a grade.
     *
     * @param name    name of assessment
     * @param weight  weight of assessment
     * @param grade   grade of assessment
     * @param dueDate date the assessment is due
     */
    public Assessment(String name, double weight, Double grade, Date dueDate) {
        this.name = name;
        if (0 > weight || weight > 100) {
            throw new IllegalArgumentException("Weight must be between 0 and 100.");
        }
        this.weight = weight;
        if (grade != null && (0 > grade || grade > 100)) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        this.grade = grade;
        this.dueDate = dueDate;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public Double getGrade() {
        return grade;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setGrade(Double grade) {
        if (grade != null && (grade < 0 || grade > 100)){
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        this.grade = grade;
    }
}
