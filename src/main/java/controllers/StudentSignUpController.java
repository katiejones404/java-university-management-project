package controllers;

import graduate.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import model.core.*;

import java.io.IOException;

public class StudentSignUpController {
  @FXML
  private TextField firstName;

  @FXML
  private TextField middleName;

  @FXML
  private TextField lastName;

  @FXML
  private TextField uscID;

  @FXML
  private TextField vipID;

  @FXML
  private TextField username;

  @FXML
  private ComboBox<String> major;

  @FXML
  void initialize() {
    major.getItems().clear();
    Majors.getInstance().getMajors().stream()
            .map(x -> x.getName())
            .forEach(x -> major.getItems().add(x));
  }
  
  @FXML
  void btnBackToPrimary(ActionEvent event) throws IOException {
    App.setRoot("primary");
  }
  
  @FXML
  void btnCreateAccount(ActionEvent event) throws IOException {
    String mjrString = major.getSelectionModel().getSelectedItem();
    if (mjrString == null) return;
    Major mjr = Majors.getInstance().getMajors().stream()
            .filter(x -> x.getName().equals(mjrString))
            .findAny().get();
    
    Student student = new Student(firstName.getText(), middleName.getText(), lastName.getText(), uscID.getText(),
            vipID.getText(), username.getText(), mjr);
    Students.getInstance().getStudents().add(student);
    AppFacade.getInstance().setUser(student);
    App.setRoot("student_home");
  }
}
