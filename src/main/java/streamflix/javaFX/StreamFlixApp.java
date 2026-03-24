package streamflix.javaFX;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import streamflix.javaFX.util.SceneManager;

public class StreamFlixApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("StreamFlix Studio - Login");
        
        Scene loginScene = createLoginScene(primaryStage);
        
        primaryStage.setScene(loginScene);
        primaryStage.setWidth(1200);
        primaryStage.setHeight(800);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);
        primaryStage.show();
    }

    private Scene createLoginScene(Stage stage) {
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: linear-gradient(135deg, #E50914 0%, #B20710 100%);");
        
        VBox loginCard = new VBox(20);
        loginCard.setAlignment(Pos.CENTER);
        loginCard.setMaxWidth(400);
        loginCard.setMaxHeight(500);
        loginCard.setStyle(
            "-fx-background-color: rgba(20, 20, 20, 0.95);" +
            "-fx-background-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(229, 9, 20, 0.4), 30, 0, 0, 10);" +
            "-fx-padding: 40;"
        );
        
        Label title = new Label("StreamFlix");
        title.setFont(Font.font("System", FontWeight.BOLD, 42));
        title.setStyle("-fx-text-fill: #E50914;");
        
        Label subtitle = new Label("Stream. Create. Inspire.");
        subtitle.setFont(Font.font("System", 14));
        subtitle.setStyle("-fx-text-fill: #999;");
        
        TextField emailField = new TextField();
        emailField.setPromptText("Enter any email");
        emailField.setStyle(
            "-fx-pref-height: 50;" +
            "-fx-font-size: 14;" +
            "-fx-background-color: #333;" +
            "-fx-text-fill: white;" +
            "-fx-prompt-text-fill: #666;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #555;" +
            "-fx-border-radius: 8;" +
            "-fx-padding: 0 15;"
        );
        
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password (optional)");
        passwordField.setStyle(
            "-fx-pref-height: 50;" +
            "-fx-font-size: 14;" +
            "-fx-background-color: #333;" +
            "-fx-text-fill: white;" +
            "-fx-prompt-text-fill: #666;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #555;" +
            "-fx-border-radius: 8;" +
            "-fx-padding: 0 15;"
        );
        
        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 12;");
        errorLabel.setVisible(false);
        
        Button loginButton = new Button("Sign In");
        loginButton.setPrefWidth(Double.MAX_VALUE);
        loginButton.setPrefHeight(50);
        loginButton.setStyle(
            "-fx-background-color: #E50914;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 16;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;"
        );
        
        loginButton.setOnMouseEntered(e -> 
            loginButton.setStyle(
                "-fx-background-color: #f40612;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 16;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
            )
        );
        
        loginButton.setOnMouseExited(e -> 
            loginButton.setStyle(
                "-fx-background-color: #E50914;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 16;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
            )
        );
        
        loginButton.setOnAction(e -> {
            String email = emailField.getText().trim();
            
            if (email.isEmpty()) {
                errorLabel.setText("Please enter an email address");
                errorLabel.setVisible(true);
            } else {
                try {
                    SceneManager.initialize(stage);
                    SceneManager.switchToMain();
                } catch (Exception ex) {
                    errorLabel.setText("Error loading main screen");
                    errorLabel.setVisible(true);
                    ex.printStackTrace();
                }
            }
        });
        
        emailField.setOnAction(e -> loginButton.fire());
        passwordField.setOnAction(e -> loginButton.fire());
        
        Button guestButton = new Button("Continue as Guest");
        guestButton.setPrefWidth(Double.MAX_VALUE);
        guestButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #E50914;" +
            "-fx-font-size: 14;" +
            "-fx-cursor: hand;" +
            "-fx-underline: true;"
        );
        
        guestButton.setOnAction(e -> {
            try {
                SceneManager.initialize(stage);
                SceneManager.switchToMain();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        
        VBox emailBox = new VBox(8);
        emailBox.getChildren().addAll(
            createLabel("Email"), 
            emailField
        );
        
        VBox passwordBox = new VBox(8);
        passwordBox.getChildren().addAll(
            createLabel("Password"), 
            passwordField
        );
        
        loginCard.getChildren().addAll(
            title,
            subtitle,
            new VBox(15),
            emailBox,
            passwordBox,
            errorLabel,
            loginButton,
            guestButton
        );
        
        root.getChildren().add(loginCard);
        
        Scene scene = new Scene(root);
        
        try {
            scene.getStylesheets().add(
                getClass().getResource("/css/style.css").toExternalForm()
            );
        } catch (Exception ex) {
            System.out.println("CSS file not found, using inline styles");
        }
        
        return scene;
    }
    
    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: #999; -fx-font-size: 13;");
        return label;
    }

    public static void main(String[] args) {
        launch(args);
    }
}