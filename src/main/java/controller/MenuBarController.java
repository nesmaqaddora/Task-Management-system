package controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuBar;

public class MenuBarController {

    @FXML private MenuBar menuBar;


    private String currentFontFamily = "Arial";
    private String currentFontSize = "14px";
    private String currentFontStyle = "normal";

    @FXML
    public void handleExit() {
        Platform.exit();
    }

    @FXML
    public void showAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("System Information");
        alert.setHeaderText("Task Management System");

        alert.setContentText("Version 1.0\nDeveloped by: Nesma\nProgramming III Lab Assignment");
        alert.showAndWait();
    }


    @FXML
    public void setFontArial() {
        currentFontFamily = "Arial";
        updateStyle();
    }

    @FXML
    public void setFontTimes() {
        currentFontFamily = "'Times New Roman'";
        updateStyle();
    }

    @FXML
    public void setFontLarge() {
        currentFontSize = "18px";
        updateStyle();
    }

    @FXML
    public void setFontNormal() {
        currentFontSize = "14px";
        updateStyle();
    }

    @FXML
    public void setFontBold() {
        currentFontStyle = "bold";
        updateStyle();
    }


    private void updateStyle() {
        if (menuBar != null && menuBar.getScene() != null) {
            String style = String.format("-fx-font-family: %s; -fx-font-size: %s; -fx-font-weight: %s;",
                    currentFontFamily, currentFontSize, currentFontStyle);
            menuBar.getScene().getRoot().setStyle(style);
        }
    }
}