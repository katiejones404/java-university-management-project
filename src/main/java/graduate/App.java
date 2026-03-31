package graduate;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import model.core.AppFacade;
import model.core.DataLoader;
import model.core.Student;

import java.io.IOException;
import java.util.Objects;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private Stage primaryStage;
    private Parent root;

    @Override
    public void start(Stage primaryStage) throws Exception {
        root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/graduate/primary.fxml")));
        primaryStage.setTitle("Gamecock Graduate");
        primaryStage.setScene(scene = new Scene(root, 600, 400));
        primaryStage.getIcons().add(new Image("file:graduate/images/graduate-logo.png"));
        primaryStage.show();
        this.primaryStage = primaryStage;
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    public void changeScene(String fxmlFile, Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
        root = loader.load();
        stage.setScene(new Scene(root));
        stage.show();
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        DataLoader.loadData();
        launch();
    }

    public static String getUserHome() {
        if (AppFacade.getInstance().getUser() instanceof Student) {
            return "student_home";
        } else {
            return "advisor_home";
        }
    }
}