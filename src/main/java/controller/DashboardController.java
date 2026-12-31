package controller;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import model.CourseManager;
import model.Course;
import java.util.List;

public class DashboardController {
    @FXML
    private VBox centerContent;
    @FXML
    private VBox dashboardContent;
    @FXML
    private Button dashboardButton;
    @FXML
    private Button coursesButton;
    @FXML
    private Button addCourseButton;
    @FXML
    private Button settingsButton;
    private CourseManager courseManager;
    private TextField coursecodeField;
    private TextField coursenameField;
    private TextField professorField;
    private TextField roomField;
    private Button submit;
    private Label error;
    @FXML
    private VBox courseDetailContent;

    @FXML
    public void handleDashboard(){
        centerContent.getChildren().clear();
        centerContent.setVisible(false);
        centerContent.setManaged(false);
        dashboardContent.setVisible(true);
        dashboardContent.setManaged(true);
        courseDetailContent.setVisible(false);
        courseDetailContent.setManaged(false);
    }

    @FXML
    public void handleCourses(){
        centerContent.getChildren().clear();
        centerContent.setVisible(true);
        centerContent.setManaged(true);
        dashboardContent.setVisible(false);
        dashboardContent.setManaged(false);
        courseDetailContent.setVisible(false);
        courseDetailContent.setManaged(false);
        List<Course> courses = courseManager.getCourses();
        if (courses.isEmpty()){
        centerContent.getChildren().add(new Label("You haven't added any courses yet!"));
        }
        for (Course c: courses){
            VBox courseTemplate = new VBox(10);
            courseTemplate.setPadding(new Insets(15));
            courseTemplate.setStyle("-fx-background-color: #D3D3D3 ; -fx-background-radius: 15; -fx-border-radius: 15; -fx-border-color: #000000");
            courseTemplate.getChildren().add(new Label(c.getCourseCode()));
            courseTemplate.getChildren().add(new Label(c.getCourseName()));
            courseTemplate.getChildren().add(new Label(c.getProfessor()));
            courseTemplate.getChildren().add(new Label(c.getRoom()));
            centerContent.getChildren().add(courseTemplate);
            courseTemplate.setOnMouseClicked(e -> showCourseDetail(c));
        }
    }

    @FXML
    public void showCourseDetail(Course c){
        centerContent.setVisible(false);
        centerContent.setManaged(false);
        dashboardContent.setVisible(false);
        dashboardContent.setManaged(false);
        courseDetailContent.setVisible(true);
        courseDetailContent.setManaged(true);

        Button returnToCourses = new Button("Back to Courses");

        courseDetailContent.getChildren().clear();
        courseDetailContent.getChildren().add(returnToCourses);
        courseDetailContent.getChildren().add(new Label("Course Code: " + c.getCourseCode()));
        courseDetailContent.getChildren().add(new Label("Course Name: " + c.getCourseName()));
        courseDetailContent.getChildren().add(new Label("Professor: " + c.getProfessor()));
        courseDetailContent.getChildren().add(new Label("Room: " + c.getRoom()));

        returnToCourses.setOnMouseClicked(e -> handleCourses());

    }

    @FXML
    public void handleAddingCourses(){
        centerContent.setVisible(true);
        centerContent.setManaged(true);
        dashboardContent.setVisible(false);
        dashboardContent.setManaged(false);
        courseDetailContent.setVisible(false);
        courseDetailContent.setManaged(false);
        centerContent.getChildren().clear();

        centerContent.getChildren().addAll(
            new Label("Enter Course Code: "),
            coursecodeField = new TextField(),
            new Label("Enter Course Name: "),
            coursenameField = new TextField(),
            new Label("Enter Professor Name: "),
            professorField = new TextField(),
            new Label("Enter Room: "),
            roomField = new TextField(),
                submit = new Button("Add Course")
            );
        error = new Label("All fields must be filled!");
        submit.setOnAction(e -> handleSubmit());

    }

    @FXML
    public void handleSubmit(){
        if ((coursecodeField.getText().isBlank() || coursenameField.getText().isBlank() ||
                professorField.getText().isBlank() || roomField.getText().isBlank())) {
            if (!centerContent.getChildren().contains(error)) {
                centerContent.getChildren().add(error);
            }
        }
        else {
            if (centerContent.getChildren().contains(error)) {
                centerContent.getChildren().remove(error);
            }
            Course newCourse = new Course(coursecodeField.getText(), coursenameField.getText()
                    , professorField.getText(), roomField.getText());
            if (courseManager.addCourse(newCourse)) {
                handleCourses();
            }
            else{
                centerContent.getChildren().add(new Label("Unable to add course!"));
            }
        }
    }

    @FXML
    public void handleSettings(){

    }

    @FXML
    public void initialize(){
        courseManager = new CourseManager();

        dashboardContent.setVisible(true);
        dashboardContent.setManaged(true);
        centerContent.setVisible(false);
        centerContent.setManaged(false);
        courseDetailContent.setVisible(false);
        courseDetailContent.setManaged(false);
    }
}


