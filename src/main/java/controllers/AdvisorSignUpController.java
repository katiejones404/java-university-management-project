package controllers;

import graduate.App;
import javafx.fxml.FXML;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import model.core.Advisor;
import model.core.Advisors;
import model.core.AppFacade;

public class AdvisorSignUpController {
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
  public void btnBackToPrimary(ActionEvent event) throws IOException {
    App.setRoot("primary");
  }
  
  @FXML
  public void btnCreateAccount(ActionEvent event) throws IOException {
    Advisor advisor = new Advisor(firstName.getText(), middleName.getText(), lastName.getText(),
            uscID.getText(), vipID.getText(), username.getText());
    Advisors.getInstance().getAdvisors().add(advisor);
    AppFacade.getInstance().setUser(advisor);
    App.setRoot("advisor_home");
  }
}
