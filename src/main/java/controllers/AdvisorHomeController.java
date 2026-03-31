package controllers;

import graduate.App;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.fxml.Initializable;
import javafx.event.ActionEvent;
//import model.*;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import model.core.*;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import javax.swing.*;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class AdvisorHomeController {
    @FXML
    private Label advisorNameLabel;
    @FXML
    private ListView<String> listAdvisees;

    @FXML
    public void initialize() {
        Optional<Advisor> advisorOptional = AppFacade.getInstance().tryGetAdvisor();
        if(!advisorOptional.isPresent()) return;
        Advisor advisor = advisorOptional.get();
        advisorNameLabel.setText(advisor.getFirstName() + " " + advisor.getLastName());

        ObservableList<String> names = FXCollections.observableArrayList();
        for (Student student : advisor.getAdvisees()) {
            names.add(student.getFirstName() + " " + student.getLastName() + " Major: " + student.getMajor().getName());
        }
        listAdvisees.setItems(names);
    }

    @FXML
    public void btnLogOut(ActionEvent event) throws IOException {
        App.setRoot("primary");
    }

    @FXML
    public void btnViewAllStudents(ActionEvent event) throws IOException {
      App.setRoot("viewAllStudents");
    }

    @FXML
    public void viewAllAdvisors(ActionEvent event) throws IOException {
        
    }
}
