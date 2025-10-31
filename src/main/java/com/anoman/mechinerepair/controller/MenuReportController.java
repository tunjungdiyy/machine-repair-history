package com.anoman.mechinerepair.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class MenuReportController {
    public HBox btnListMachine;
    public HBox btnListPart;
    public HBox btnListRepairMachine;
    public HBox btnUseOfPartRecap;
    public HBox btnUseOfPartDetails;
    public HBox btnUseOfPartMachineDetail;

    public void fncListMachine(MouseEvent mouseEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuController.class.getResource("/com/anoman/mechinerepair/review-list-machine-view.fxml"));
        Parent root = fxmlLoader.load();

        Stage dialogStage = new Stage();
        dialogStage.setScene(new Scene(root));
        ReviewMachineListController controller = fxmlLoader.getController();
        dialogStage.initStyle(StageStyle.UNDECORATED);
        dialogStage.initModality(Modality.WINDOW_MODAL);
        dialogStage.initOwner(btnListMachine.getScene().getWindow());
        dialogStage.showAndWait();
    }

    public void fncListPart(MouseEvent mouseEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuController.class.getResource("/com/anoman/mechinerepair/review-list-sparepart-view.fxml"));
        Parent root = fxmlLoader.load();

        Stage dialogStage = new Stage();
        dialogStage.setScene(new Scene(root));
        ReviewSparePartListController controller = fxmlLoader.getController();
        dialogStage.initStyle(StageStyle.UNDECORATED);
        dialogStage.initModality(Modality.WINDOW_MODAL);
        dialogStage.initOwner(btnListMachine.getScene().getWindow());
        dialogStage.showAndWait();
    }

    public void fncListRepair(MouseEvent mouseEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuController.class.getResource("/com/anoman/mechinerepair/review-list-repair-view.fxml"));
        Parent root = fxmlLoader.load();

        Stage dialogStage = new Stage();
        dialogStage.setScene(new Scene(root));
        ReviewRepairListController controller = fxmlLoader.getController();
        dialogStage.initStyle(StageStyle.UNDECORATED);
        dialogStage.initModality(Modality.WINDOW_MODAL);
        dialogStage.initOwner(btnListMachine.getScene().getWindow());
        dialogStage.showAndWait();
    }

    public void fncUseOfPartRecap(MouseEvent mouseEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuController.class.getResource("/com/anoman/mechinerepair/review-list-recap-use-part-view.fxml"));
        Parent root = fxmlLoader.load();

        Stage dialogStage = new Stage();
        dialogStage.setScene(new Scene(root));
        ReviewUseOfPartRecapController controller = fxmlLoader.getController();
        dialogStage.initStyle(StageStyle.UNDECORATED);
        dialogStage.initModality(Modality.WINDOW_MODAL);
        dialogStage.initOwner(btnListMachine.getScene().getWindow());
        dialogStage.showAndWait();
    }

    public void fncUseOfPartDetail(MouseEvent mouseEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuController.class.getResource("/com/anoman/mechinerepair/review-list-detail-use-part-view.fxml"));
        Parent root = fxmlLoader.load();

        Stage dialogStage = new Stage();
        dialogStage.setScene(new Scene(root));
        ReviewListDetailUseOfPartController controller = fxmlLoader.getController();
        dialogStage.initStyle(StageStyle.UNDECORATED);
        dialogStage.initModality(Modality.WINDOW_MODAL);
        dialogStage.initOwner(btnListMachine.getScene().getWindow());
        dialogStage.showAndWait();
    }

    public void fncUseOfPartMachine(MouseEvent mouseEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuController.class.getResource("/com/anoman/mechinerepair/review-list-detail-repair-machine-view.fxml"));
        Parent root = fxmlLoader.load();

        Stage dialogStage = new Stage();
        dialogStage.setScene(new Scene(root));
        ReviewListDetailRepairMachineController controller = fxmlLoader.getController();
        dialogStage.initStyle(StageStyle.UNDECORATED);
        dialogStage.initModality(Modality.WINDOW_MODAL);
        dialogStage.initOwner(btnListMachine.getScene().getWindow());
        dialogStage.showAndWait();
    }


}
