package controllers;

import graduate.App;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseEvent;
import model.core.AppFacade;
import model.core.Course;
import model.core.Student;

import java.io.IOException;
import java.util.Optional;

public class StudentHomeController {

    @FXML
    private Label lblClassGPA;

    @FXML
    private Label lblProgress;

    @FXML
    private Label nameLabel;

    @FXML
    private Slider sldrProgress;
    
    @FXML
    private ListView<String> listCourses;
    
    @FXML
    public void initialize() {
        Optional<Student> studentOptional = AppFacade.getInstance().tryGetStudent();
        if (!studentOptional.isPresent()) return;
        Student student = studentOptional.get();
        
        nameLabel.setText(student.getFirstName() + " " + student.getLastName());
        lblClassGPA.setText("" + student.calcGPA());
        sldrProgress.setValue(student.calcDegreeProgress());
        lblProgress.setText("You are " + (int)student.calcDegreeProgress() + "% done with your degree!");

        ObservableList<String> names = FXCollections.observableArrayList();
        for (Course course : student.getCurrentCourses()) {
            names.add(course.getSubject() + " " + course.getCourseNumber() + ": " + course.getName());
        }
        listCourses.setItems(names);
    }

    @FXML
    void browseCourses(MouseEvent event) throws IOException {
        App.setRoot("browseclasses");
    }

    @FXML
    void btn8SemesterPlan(ActionEvent event) throws IOException {
        Optional<Student> studentOpt = AppFacade.getInstance().tryGetStudent();
        assert(studentOpt.isEmpty());
        if (studentOpt.isEmpty()) return;
        Student student = studentOpt.get();
        if (student.getMajor().getName().contains("Computer Science")) {
            App.setRoot("csplan1");
        } else {
            App.setRoot("cisplan1");
        }
    }

    @FXML
    void btnBrowseCourses(ActionEvent event) throws IOException {
        App.setRoot("browseclasses");
    }

    @FXML
    void btnChangeMajorMinor(ActionEvent event) throws IOException {
        App.setRoot("addminor");
    }

    @FXML
    void btnLogout(ActionEvent event) throws IOException {
        AppFacade.getInstance().logout();
        App.setRoot("primary");
    }

    @FXML
    void btnViewMinors(ActionEvent event) throws IOException {
        App.setRoot("viewminors");
    }

    @FXML
    void btnViewNotes(ActionEvent event) throws IOException {
        App.setRoot("studentviewnotes");
    }

}
