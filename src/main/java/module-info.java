module graduate {
  requires javafx.controls;
  requires javafx.fxml;
  requires json.simple;
  requires org.junit.jupiter.api;
  requires junit;
  requires java.desktop;

  opens graduate to javafx.fxml, org.junit.jupiter.api, junit;
  exports graduate;
  opens controllers to javafx.fxml;
  exports controllers;
  
  opens model.core to javafx.fxml;
  exports model.core;
}
