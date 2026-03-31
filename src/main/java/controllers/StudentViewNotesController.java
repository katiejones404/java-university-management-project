package controllers;

import graduate.App;
import javafx.fxml.FXML;

import javafx.event.ActionEvent;
import javafx.scene.control.ListView;
import model.core.AppFacade;
import model.core.Student;

import java.io.IOException;
import java.util.Optional;

public class StudentViewNotesController {
  
  @FXML
  ListView<String> txtNotes;
  
  @FXML
  void initialize() {
    txtNotes.getItems().clear();
    Optional<Student> studentOptional = AppFacade.getInstance().tryGetStudent();
    if (studentOptional.isEmpty()) return;
    Student student = studentOptional.get();
    
    txtNotes.getItems().addAll(student.getNotes());
  }
  
  @FXML
  private void btnBack(ActionEvent event) throws IOException {
    App.setRoot(App.getUserHome());
  }

  @FXML
  private void returnToHome(ActionEvent event) throws IOException {
    App.setRoot(App.getUserHome());
  }
}
