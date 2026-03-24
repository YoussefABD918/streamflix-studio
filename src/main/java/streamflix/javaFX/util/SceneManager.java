package streamflix.javaFX.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {
    private static Stage primaryStage;
    private static Scene mainScene;

    public static void initialize(Stage stage) {
        primaryStage = stage;
    }

    public static void switchToMain() throws Exception {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/fxml/main.fxml"));
        Parent root = loader.load();
        
        mainScene = new Scene(root);
        mainScene.getStylesheets().add(
            SceneManager.class.getResource("/css/style.css").toExternalForm()
        );
        
        primaryStage.setScene(mainScene);
        primaryStage.setTitle("StreamFlix Studio");
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }
}