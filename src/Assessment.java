import java.util.Date;

public class Assessment{

    private String name;
    private double weight;
    private Double grade;
    private Date dueDate;

    public Assessment(String name, double weight, Date dueDate){
        this.name = name;
        this.weight = weight;
        this.grade = null;
        this.dueDate = dueDate;
    }

    public Assessment(String name, double weight, Double grade, Date dueDate){
        this.name = name;
        this.weight = weight;
        this.grade = grade;
        this.dueDate = dueDate;
    }

    public String getName() {
        return name;
    }

    public double getWeight(){
        return weight;
    }

    public Double getGrade() {
        return grade;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setGrade(Double grade) {
        this.grade = grade;
    }
}
