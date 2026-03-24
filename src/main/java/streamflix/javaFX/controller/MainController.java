package streamflix.javaFX.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

public class MainController {
    
    @FXML private StackPane contentArea;
    @FXML private Button homeBtn;
    @FXML private Button moviesBtn;
    @FXML private Button seriesBtn;
    @FXML private Button myListBtn;
    @FXML private TextField searchField;
    
    @FXML
    public void initialize() {
        showHome(); // Show home page by default
    }
    
    @FXML
    private void showHome() {
        loadView("/fxml/home.fxml");
        setActiveButton(homeBtn);
    }
    
    @FXML
    private void showMovies() {
        loadView("/fxml/home.fxml"); // For now, same as home
        setActiveButton(moviesBtn);
    }
    
    @FXML
    private void showSeries() {
        loadView("/fxml/home.fxml"); // For now, same as home
        setActiveButton(seriesBtn);
    }
    
    @FXML
    private void showMyList() {
        loadView("/fxml/projects.fxml"); // Your uploaded videos
        setActiveButton(myListBtn);
    }
    
    private void loadView(String fxmlPath) {
        try {
            Parent view = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentArea.getChildren().setAll(view);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void setActiveButton(Button activeBtn) {
        homeBtn.getStyleClass().remove("active");
        moviesBtn.getStyleClass().remove("active");
        seriesBtn.getStyleClass().remove("active");
        myListBtn.getStyleClass().remove("active");
        
        if (activeBtn != null) {
            activeBtn.getStyleClass().add("active");
        }
    }
}