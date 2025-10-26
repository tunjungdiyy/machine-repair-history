package com.anoman.mechinerepair.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import lombok.Setter;

import java.io.IOException;

public class MenuMasterDataController {
    public HBox btnMachineCategory;
    public HBox btnMachine;
    public HBox btnSparePart;
    public ScrollPane bodyContent;
    public BorderPane mainContent;
    @Setter
    public Stage stage;
    public HBox btnUnit;

    public void initialize() {
        showContent("/com/anoman/mechinerepair/submenu-masterdata-category-machine-view.fxml");
    }

    public void fncBtnMachineCategory(MouseEvent mouseEvent) {
        showContent("/com/anoman/mechinerepair/submenu-masterdata-category-machine-view.fxml");
    }

    public void fncBtnMachine(MouseEvent mouseEvent) {
        showContent("/com/anoman/mechinerepair/submenu-masterdata-machine-view.fxml");
    }

    public void fncBtnSparePart(MouseEvent mouseEvent) {
        showContent("/com/anoman/mechinerepair/submenu-masterdata-sparepart-view.fxml");
    }

    public void fncBtnUnit(MouseEvent mouseEvent) {
        showContent("/com/anoman/mechinerepair/submenu-masterdata-units-view.fxml");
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
