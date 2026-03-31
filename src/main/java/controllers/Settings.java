package controllers;

import graduate.App;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class Settings {

    @FXML
    public void logout(MouseEvent event)throws IOException {
        App app = new App();
        app.changeScene("/graduate/login.fxml", (Stage) ((Node) event.getSource()).getScene().getWindow());

    }

    @FXML
    public void returnToHome(MouseEvent event) throws IOException {
        App app = new App();
        app.changeScene("/graduate/student_home.fxml", (Stage) ((Node) event.getSource()).getScene().getWindow());
    }
}
