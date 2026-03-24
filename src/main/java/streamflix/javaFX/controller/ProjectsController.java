package streamflix.javaFX.controller;
import javafx.fxml.FXML;
import javafx.scene.layout.FlowPane;
import streamflix.javaFX.model.Movie;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.effect.DropShadow;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ProjectsController {
    
    @FXML private FlowPane projectsContainer;
    
    private List<Movie> myProjects = new ArrayList<>();
    
    @FXML
    public void initialize() {
        loadProjects();
    }
    
    private void loadProjects() {
        // Load existing projects (for now, just sample data)
        // In real app, load from database
        if (myProjects.isEmpty()) {
            // Add some sample projects
            myProjects.add(new Movie(
                "My First Upload",
                "",
                "C:/Videos/sample1.mp4",
                "My first video uploaded to StreamFlix",
                "Personal",
                45,
                8.5
            ));
            myProjects.add(new Movie(
                "Travel Vlog",
                "",
                "C:/Videos/travel.mp4",
                "Amazing trip to the mountains",
                "Vlog",
                30,
                9.0
            ));
        }
        
        displayProjects();
    }
    
    private void displayProjects() {
        projectsContainer.getChildren().clear();
        
        for (Movie project : myProjects) {
            VBox projectCard = createProjectCard(project);
            projectsContainer.getChildren().add(projectCard);
        }
    }
    
    private VBox createProjectCard(Movie project) {
        VBox card = new VBox(15);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPrefWidth(280);
        card.setStyle(
            "-fx-background-color: #1a1a1a;" +
            "-fx-background-radius: 12;" +
            "-fx-padding: 20;" +
            "-fx-border-color: #2a2a2a;" +
            "-fx-border-width: 1;" +
            "-fx-border-radius: 12;"
        );
        
        // Thumbnail placeholder
        StackPane thumbnail = new StackPane();
        thumbnail.setPrefSize(240, 135);
        thumbnail.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #2a2a2a, #1a1a1a);" +
            "-fx-border-color: #E50914;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;"
        );
        
        Label thumbnailText = new Label("🎬");
        thumbnailText.setStyle("-fx-font-size: 48px;");
        thumbnail.getChildren().add(thumbnailText);
        
        // Title
        Label title = new Label(project.getTitle());
        title.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;"
        );
        title.setWrapText(true);
        title.setMaxWidth(240);
        
        // Info row
        HBox infoRow = new HBox(10);
        infoRow.setAlignment(Pos.CENTER);
        
        Label category = new Label(project.getCategory());
        category.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 11px;" +
            "-fx-padding: 3 8;" +
            "-fx-background-color: #E50914;" +
            "-fx-background-radius: 3;"
        );
        
        Label duration = new Label(project.getDuration() + " min");
        duration.setStyle("-fx-text-fill: #999; -fx-font-size: 12px;");
        
        infoRow.getChildren().addAll(category, duration);
        
        // Buttons
        HBox buttonRow = new HBox(10);
        buttonRow.setAlignment(Pos.CENTER);
        
        Button playBtn = new Button("▶ Play");
        playBtn.setStyle(
            "-fx-background-color: #E50914;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 12px;" +
            "-fx-padding: 8 15;" +
            "-fx-background-radius: 5;" +
            "-fx-cursor: hand;"
        );
        playBtn.setOnAction(e -> playProject(project));
        
        Button deleteBtn = new Button("🗑");
        deleteBtn.setStyle(
            "-fx-background-color: #2a2a2a;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 12px;" +
            "-fx-padding: 8 12;" +
            "-fx-background-radius: 5;" +
            "-fx-cursor: hand;"
        );
        deleteBtn.setOnAction(e -> deleteProject(project));
        
        buttonRow.getChildren().addAll(playBtn, deleteBtn);
        
        card.getChildren().addAll(thumbnail, title, infoRow, buttonRow);
        
        // Hover effect
        DropShadow glow = new DropShadow();
        glow.setColor(Color.web("#E50914"));
        glow.setRadius(15);
        
        card.setOnMouseEntered(e -> card.setEffect(glow));
        card.setOnMouseExited(e -> card.setEffect(null));
        
        return card;
    }
    
    @FXML
    private void createNewProject() {
        // Create dialog for new project
        Dialog<Movie> dialog = new Dialog<>();
        dialog.setTitle("New Project");
        dialog.setHeaderText("Add a new video to your library");
        
        // Set dialog style
        DialogPane dialogPane = dialog.getDialogPane();
        dialogPane.setStyle(
            "-fx-background-color: #1a1a1a;" +
            "-fx-border-color: #E50914;" +
            "-fx-border-width: 2;"
        );
        
        // Add buttons
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);
        
        // Create form
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        grid.setStyle("-fx-background-color: #1a1a1a;");
        
        TextField titleField = new TextField();
        titleField.setPromptText("Video Title");
        styleTextField(titleField);
        
        TextField videoPathField = new TextField();
        videoPathField.setPromptText("Video file path");
        videoPathField.setEditable(false);
        styleTextField(videoPathField);
        
        Button browseBtn = new Button("Browse...");
        browseBtn.setStyle(
            "-fx-background-color: #E50914;" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;"
        );
        
        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Description");
        descriptionArea.setPrefRowCount(3);
        descriptionArea.setStyle(
            "-fx-background-color: #2a2a2a;" +
            "-fx-text-fill: white;" +
            "-fx-prompt-text-fill: #666;" +
            "-fx-border-color: #3a3a3a;" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;"
        );
        
        ComboBox<String> categoryBox = new ComboBox<>();
        categoryBox.getItems().addAll("Action", "Drama", "Comedy", "Documentary", "Vlog", "Personal");
        categoryBox.setValue("Personal");
        categoryBox.setStyle(
            "-fx-background-color: #2a2a2a;" +
            "-fx-text-fill: white;"
        );
        
        TextField durationField = new TextField();
        durationField.setPromptText("Duration (minutes)");
        styleTextField(durationField);
        
        // Browse button action
        browseBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Video File");
            fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Video Files", "*.mp4", "*.avi", "*.mkv", "*.mov"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
            );
            
            File selectedFile = fileChooser.showOpenDialog(dialog.getOwner());
            if (selectedFile != null) {
                videoPathField.setText(selectedFile.getAbsolutePath());
            }
        });
        
        // Add to grid
        grid.add(createLabel("Title:"), 0, 0);
        grid.add(titleField, 1, 0);
        
        grid.add(createLabel("Video File:"), 0, 1);
        HBox videoBox = new HBox(10, videoPathField, browseBtn);
        grid.add(videoBox, 1, 1);
        
        grid.add(createLabel("Description:"), 0, 2);
        grid.add(descriptionArea, 1, 2);
        
        grid.add(createLabel("Category:"), 0, 3);
        grid.add(categoryBox, 1, 3);
        
        grid.add(createLabel("Duration:"), 0, 4);
        grid.add(durationField, 1, 4);
        
        dialog.getDialogPane().setContent(grid);
        
        // Convert result
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                try {
                    String title = titleField.getText();
                    String videoPath = videoPathField.getText();
                    String description = descriptionArea.getText();
                    String category = categoryBox.getValue();
                    int duration = Integer.parseInt(durationField.getText().isEmpty() ? "0" : durationField.getText());
                    
                    if (title.isEmpty() || videoPath.isEmpty()) {
                        showAlert("Error", "Please fill in title and select a video file");
                        return null;
                    }
                    
                    return new Movie(title, "", videoPath, description, category, duration, 0.0);
                } catch (NumberFormatException e) {
                    showAlert("Error", "Invalid duration value");
                    return null;
                }
            }
            return null;
        });
        
        // Show dialog and process result
        dialog.showAndWait().ifPresent(movie -> {
            myProjects.add(movie);
            displayProjects();
            showAlert("Success", "Project added successfully!");
        });
    }
    
    private void styleTextField(TextField field) {
        field.setStyle(
            "-fx-background-color: #2a2a2a;" +
            "-fx-text-fill: white;" +
            "-fx-prompt-text-fill: #666;" +
            "-fx-border-color: #3a3a3a;" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;" +
            "-fx-padding: 8;"
        );
    }
    
    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: white; -fx-font-size: 13px;");
        return label;
    }
    
    private void playProject(Movie project) {
        System.out.println("Playing: " + project.getTitle());
        System.out.println("Video path: " + project.getVideoUrl());
        // TODO: Open video player
        showAlert("Play Video", "Playing: " + project.getTitle() + "\nPath: " + project.getVideoUrl());
    }
    
    private void deleteProject(Movie project) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Project");
        alert.setHeaderText("Are you sure?");
        alert.setContentText("Do you want to delete \"" + project.getTitle() + "\"?");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                myProjects.remove(project);
                displayProjects();
            }
        });
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}