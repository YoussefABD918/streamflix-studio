package streamflix.javaFX.controller;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.scene.input.DragEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.input.Dragboard;
import java.io.File;
import java.util.List;

public class UploadController {
    
    @FXML private VBox uploadDropzone;
    @FXML private Label uploadStatusLabel;
    
    @FXML
    public void initialize() {
        setupDragAndDrop();
    }
    
    private void setupDragAndDrop() {
        // Handle drag over
        uploadDropzone.setOnDragOver(event -> {
            if (event.getGestureSource() != uploadDropzone && event.getDragboard().hasFiles()) {
                event.acceptTransferModes(TransferMode.COPY);
                uploadDropzone.setStyle(uploadDropzone.getStyle() + "-fx-border-color: #f40612;");
            }
            event.consume();
        });
        
        // Handle drag exit
        uploadDropzone.setOnDragExited(event -> {
            uploadDropzone.setStyle(uploadDropzone.getStyle().replace("-fx-border-color: #f40612;", "-fx-border-color: #E50914;"));
            event.consume();
        });
        
        // Handle file drop
        uploadDropzone.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean success = false;
            
            if (db.hasFiles()) {
                success = true;
                List<File> files = db.getFiles();
                for (File file : files) {
                    if (isVideoFile(file)) {
                        uploadFile(file);
                    } else {
                        showError("Please select a video file (mp4, mov, avi, mkv)");
                    }
                }
            }
            
            event.setDropCompleted(success);
            event.consume();
        });
    }
    
    @FXML
    private void browseFiles() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Video File");
        
        // File filters
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Video Files", "*.mp4", "*.mov", "*.avi", "*.mkv", "*.wmv"),
            new FileChooser.ExtensionFilter("All Files", "*.*")
        );
        
        File selectedFile = fileChooser.showOpenDialog(uploadDropzone.getScene().getWindow());
        
        if (selectedFile != null) {
            uploadFile(selectedFile);
        }
    }
    
    private void uploadFile(File file) {
        System.out.println("Uploading file: " + file.getName());
        System.out.println("File size: " + (file.length() / 1024 / 1024) + " MB");
        
        // Show upload progress (in real app, this would be async)
        if (uploadStatusLabel != null) {
            uploadStatusLabel.setText("Uploading: " + file.getName() + " (" + (file.length() / 1024 / 1024) + " MB)");
            uploadStatusLabel.setStyle("-fx-text-fill: #4ade80;");
        }
        
        // TODO: Implement actual upload logic here
        // - Create progress bar
        // - Upload to server/cloud storage
        // - Update database
        // - Show completion message
    }
    
    private boolean isVideoFile(File file) {
        String name = file.getName().toLowerCase();
        return name.endsWith(".mp4") || name.endsWith(".mov") || 
               name.endsWith(".avi") || name.endsWith(".mkv") || 
               name.endsWith(".wmv");
    }
    
    private void showError(String message) {
        if (uploadStatusLabel != null) {
            uploadStatusLabel.setText("❌ " + message);
            uploadStatusLabel.setStyle("-fx-text-fill: #ff6b6b;");
        }
    }
}