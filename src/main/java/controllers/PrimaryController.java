package controllers;

import java.io.IOException;

import graduate.App;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.core.AppFacade;

public class PrimaryController {

    @FXML
    private TextField txtUsername;

    @FXML
    private TextField txtPassword;
    
    @FXML
    private Label lblError;

    @FXML
    private TextField txtFirstName;

    @FXML
    private TextField txtLastName;

    @FXML
    void btnLoginAdvisor(ActionEvent event) throws IOException {
        if (AppFacade.getInstance().loginAdvisor(txtUsername.getText(), txtPassword.getText())) {
            App.setRoot("advisor_home");
        } else {
            lblError.setText("Invalid username or password");
        }
    }

    @FXML
    void btnLoginStudent(ActionEvent event) throws IOException {
        if (AppFacade.getInstance().loginStudent(txtUsername.getText(), txtPassword.getText())) {
            App.setRoot("student_home");
        } else {
            lblError.setText("Invalid username or password");
        }
    }
    
    @FXML
    void btnSignUpStudent(ActionEvent event) throws IOException {
        App.setRoot("studentsignup");
    }

    @FXML
    void btnSignUpAdvisor(ActionEvent event) throws IOException {
        App.setRoot("signup");
    }
}
