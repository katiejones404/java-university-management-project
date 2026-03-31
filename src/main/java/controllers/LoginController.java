package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;

public class LoginController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    public void loginAction() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        try {
            JSONParser parser = new JSONParser();
            JSONArray students = (JSONArray) parser.parse(new FileReader("../data/students.json"));

            for (Object obj : students) {
                JSONObject student = (JSONObject) obj;
                String studentUsername = (String) student.get("username");
                String studentPassword = (String) student.get("password");

                if (username.equals(studentUsername) && password.equals(studentPassword)) {
                    // Login successful
                    System.out.println("Login successful!");
                    return;
                }
            }

            // Login failed
            System.out.println("Invalid username or password.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
