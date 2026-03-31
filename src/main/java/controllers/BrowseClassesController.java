package controllers;

import graduate.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import model.core.Course;
import model.core.Courses;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

public class BrowseClassesController {

    @FXML
    private ListView<String> listCourses;

    @FXML
    private TextField txtSearch;
    
    @FXML
    private Label lblCourse;
    
    ArrayList<String> adjustedCourses = new ArrayList<>();
    
    @FXML
    void initialize() {
        adjustedCourses = new ArrayList<>(Courses.getInstance().getCourses().stream()
                .map(x -> x.subjectNumberName() + ": " + x.getName())
                .collect(Collectors.toList()));
        adjustedCourses.sort(String::compareToIgnoreCase);
        listCourses.getItems().clear();
        listCourses.getItems().addAll(adjustedCourses);
        listCourses.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            updateDescription(newValue);
        });
    }

    @FXML
    void btnReturn(ActionEvent event) throws IOException {
        App.setRoot(App.getUserHome());
    }

    @FXML
    void searchTyped(KeyEvent event) {
        listCourses.getItems().clear();
        listCourses.getItems().addAll(adjustedCourses.stream()
                .filter(x -> x.contains(txtSearch.getText()))
                .collect(Collectors.toList()));
        System.out.println(listCourses.getSelectionModel().getSelectedItem());
    }

    void updateDescription(String selection) {
        String finalSelection = selection.substring(0, selection.indexOf(':'));
        Optional<Course> courseOpt = Courses.getInstance().getCourses().stream()
                .filter(x -> x.subjectNumberName().equals(finalSelection))
                .findAny();
        
        if (courseOpt.isEmpty()) {
            lblCourse.setText("");
            return;
        }
        Course course = courseOpt.get();
        
        StringBuilder text = new StringBuilder();
        
        text.append(course.subjectNumberName());
        text.append(" | ");
        text.append(course.getName());
        text.append(" | ");
        text.append(course.getCreditHours());
        text.append(" credit hours\n");
        text.append(course.getDescription());
        
        lblCourse.setText(text.toString());
    }
}
