package controllers;

import graduate.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.io.IOException;

public class SemesterPlanController {
  @FXML
  void btnToBackToHome(ActionEvent event) throws IOException {
    App.setRoot("student_home");
  }

  @FXML
  void btnToCIS2(ActionEvent event) throws IOException {
    App.setRoot("cisplan2");
  }

  @FXML
  void btnToCIS3(ActionEvent event) throws IOException {
    App.setRoot("cisplan3");
  }

  @FXML
  void btnToCIS4(ActionEvent event) throws IOException {
    App.setRoot("cisplan4");
  }

  @FXML
  void btnToCIS1(ActionEvent event) throws IOException {
    App.setRoot("cisplan1");
  }

  @FXML
  void btnToCS2(ActionEvent event) throws IOException {
    App.setRoot("csplan2");
  }

  @FXML
  void btnToCS3(ActionEvent event) throws IOException {
    App.setRoot("csplan3");
  }

  @FXML
  void btnToCS4(ActionEvent event) throws IOException {
    App.setRoot("csplan4");
  }

  @FXML
  void btnToCS1(ActionEvent event) throws IOException {
    App.setRoot("csplan1");
  }
}
