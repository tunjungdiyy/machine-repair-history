package com.anoman.mechinerepair.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import lombok.Setter;

import java.io.IOException;

public class MachineRepairController {
    public HBox btnMachineRepair;
    public HBox btnUsePart;
    public ScrollPane bodyContent;
    public BorderPane mainContent;
    @Setter
    Stage stage;

    public void initialize() {
        showContent("/com/anoman/mechinerepair/submenu-repair-machinerepair-view.fxml");
    }

    public void fncBtnMachineRepair(MouseEvent mouseEvent) {
        showContent("/com/anoman/mechinerepair/submenu-repair-machinerepair-view.fxml");
    }

    public void fncBtnUsePart(MouseEvent mouseEvent) {
        showContent("/com/anoman/mechinerepair/submenu-repair-useofpart-view.fxml");
    }

    void showContent(String url) {
        try {
            BorderPane borderPane = FXMLLoader.load(getClass().getResource(url));
            bodyContent.setContent(borderPane);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
