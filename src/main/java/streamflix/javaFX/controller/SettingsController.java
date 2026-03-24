package streamflix.javaFX.controller;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ComboBox;

public class SettingsController {
    
    @FXML private CheckBox darkModeCheckbox;
    @FXML private CheckBox notificationsCheckbox;
    @FXML private CheckBox autoSaveCheckbox;
    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private ComboBox<String> qualityComboBox;
    
    @FXML
    public void initialize() {
        loadSettings();
        setupQualityOptions();
    }
    
    private void loadSettings() {
        // Load saved settings (in real app, from database/config file)
        if (darkModeCheckbox != null) {
            darkModeCheckbox.setSelected(true); // Default dark mode ON
        }
        
        if (notificationsCheckbox != null) {
            notificationsCheckbox.setSelected(true);
        }
        
        if (autoSaveCheckbox != null) {
            autoSaveCheckbox.setSelected(false);
        }
        
        // Set user info (dummy data)
        if (usernameField != null) {
            usernameField.setText("Guest User");
        }
        
        if (emailField != null) {
            emailField.setText("guest@streamflix.com");
        }
    }
    
    private void setupQualityOptions() {
        if (qualityComboBox != null) {
            qualityComboBox.getItems().addAll(
                "Auto",
                "1080p (Full HD)",
                "720p (HD)",
                "480p (SD)",
                "360p"
            );
            qualityComboBox.setValue("Auto");
        }
    }
    
    @FXML
    private void saveChanges() {
        // Get current settings
        boolean darkMode = darkModeCheckbox != null && darkModeCheckbox.isSelected();
        boolean notifications = notificationsCheckbox != null && notificationsCheckbox.isSelected();
        boolean autoSave = autoSaveCheckbox != null && autoSaveCheckbox.isSelected();
        
        // In real app: save to database/config file
        System.out.println("Saving settings:");
        System.out.println("  Dark Mode: " + darkMode);
        System.out.println("  Notifications: " + notifications);
        System.out.println("  Auto-save: " + autoSave);
        
        if (qualityComboBox != null) {
            System.out.println("  Default Quality: " + qualityComboBox.getValue());
        }
        
        // Show success message
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Settings Saved");
        alert.setHeaderText(null);
        alert.setContentText("Your settings have been saved successfully!");
        alert.showAndWait();
        
        // Apply dark mode toggle (if implemented)
        applyDarkMode(darkMode);
    }
    
    private void applyDarkMode(boolean enabled) {
        // TODO: Toggle between light/dark CSS theme
        System.out.println("Dark mode " + (enabled ? "enabled" : "disabled"));
    }
    
    @FXML
    private void resetToDefaults() {
        if (darkModeCheckbox != null) darkModeCheckbox.setSelected(true);
        if (notificationsCheckbox != null) notificationsCheckbox.setSelected(true);
        if (autoSaveCheckbox != null) autoSaveCheckbox.setSelected(false);
        if (qualityComboBox != null) qualityComboBox.setValue("Auto");
        
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Reset Complete");
        alert.setHeaderText(null);
        alert.setContentText("Settings reset to defaults.");
        alert.showAndWait();
    }
}