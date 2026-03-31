package controllers;

import graduate.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import model.core.Student;
import model.core.Students;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

public class AllStudentsController {

  @FXML
  private ListView<String> listStudents;

  @FXML
  private TextField txtSearch;

  @FXML
  private Label lblStudent;

  ArrayList<String> students = new ArrayList<>();
  

  @FXML
  void initialize() {
    students = new ArrayList<>(Students.getInstance().getStudents().stream()
            .map(x -> x.getFirstName() + " " + x.getLastName())
            .collect(Collectors.toList()));
    students.sort(String::compareToIgnoreCase);
    listStudents.getItems().clear();
    listStudents.getItems().addAll(students);
    listStudents.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
      updateDescription(newValue);
    });
  }

  @FXML
  void btnReturn(ActionEvent event) throws IOException {
    App.setRoot(App.getUserHome());
  }

  @FXML
  void searchTyped(KeyEvent event) {
    listStudents.getItems().clear();
    listStudents.getItems().addAll(students.stream()
            .filter(x -> x.contains(txtSearch.getText()))
            .collect(Collectors.toList()));
    System.out.println(listStudents.getSelectionModel().getSelectedItem());
  }

  void updateDescription(String selection) {
    Optional<Student> studentOpt = Students.getInstance().getStudents().stream()
            .filter(x -> (x.getFirstName() + " " + x.getLastName()).equals(selection))
            .findAny();

    if (studentOpt.isEmpty()) {
      lblStudent.setText("");
      return;
    }
    Student student = studentOpt.get();

    StringBuilder text = new StringBuilder();

      text.append(student.getFirstName() + " " + student.getLastName());
//    text.append(course.subjectNumberName());
      text.append(" | ");
      text.append(student.getMajor().getName());
//    text.append(course.getName());
//      text.append(" | ");
//      text.append(student.getUscID());
//    text.append(course.getCreditHours());
//    text.append(" credit hours\n");
//    text.append(course.getDescription());

    lblStudent.setText(text.toString());
  }
}