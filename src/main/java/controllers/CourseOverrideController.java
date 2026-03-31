package controllers;

import java.io.IOException;

import graduate.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class CourseOverrideController {
  @FXML
  private TextField txtCourseNumber;
  @FXML 
  TextField txtCourseCode;
  
  
  @FXML
  
  void btnBack (ActionEvent event) throws IOException{
    App.setRoot("advisorviewstudent");
  }
  @FXML
  void btnCancel(ActionEvent event) throws IOException {
    App.setRoot("advisor_home");
  }
   @FXML 
   void btnSubmit(ActionEvent event) throws IOException {
    
   }
}
