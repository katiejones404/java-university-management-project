package controllers;

import java.io.IOException;

import graduate.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class ViewAdviseesController {
  
  @FXML
  private void btnBack(ActionEvent event) throws IOException {
    App.setRoot((App.getUserHome()));
  }
}
