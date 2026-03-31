package controllers;

import graduate.App;
import javafx.fxml.FXML;

import javafx.event.ActionEvent;

import java.io.IOException;

public class ViewMinorsController {
  
  @FXML
  private void btnBack(ActionEvent event) throws IOException{
    App.setRoot(App.getUserHome());
  }
  @FXML
  private void returnToHome(ActionEvent event) throws IOException{
    App.setRoot(App.getUserHome());
  }
  
  @FXML
  private void btnToMinors1(ActionEvent event) throws IOException{
    App.setRoot("minors");
  }

  @FXML
  private void btnToMinors2(ActionEvent event) throws IOException{
    App.setRoot("minors");
  }
}
