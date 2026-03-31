package controllers;

import graduate.App;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class AddMinorController {


    @FXML
    public void returnToHome(MouseEvent event) throws IOException {
        App.setRoot("student_home");
    }
}
