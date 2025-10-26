package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import com.anoman.mechinerepair.service.machine.MachineService;
import com.anoman.mechinerepair.service.machine.MachineServiceImpl;
import com.anoman.mechinerepair.service.machinecategory.MachineCategoryService;
import com.anoman.mechinerepair.service.machinecategory.MachineCategoryServiceImpl;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Callback;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SubMenuMachineController {
    public ComboBox<String> cmBoxCategoryMachine;
    public ComboBox<String> cmBoxFilterType;
    public TextField tfSearch;
    public TableView<Machine> tableMachine;
    public TableColumn<Machine, String> codeColoumn;
    public TableColumn<Machine, String> noMcColumn;
    public TableColumn<Machine, String> brandColumn;
    public TableColumn<Machine, String> specColumn;
    public TableColumn<Machine, String> CategoryColumn;
    public TableColumn<Machine, String> statusColumn;
    public TableColumn<Machine, Void> actionColumn;
    public HBox btnAdd;
    public HBox btnSearch;
    public HBox btnRefresh;

    MachineCategoryService machineCategoryService = new MachineCategoryServiceImpl();
    MachineService machineService = new MachineServiceImpl();

    List<Machine> machineList = new ArrayList<>();
    ObservableList<Machine> observableList;

    AlertApp alertApp = new AlertApp();

    public void initialize() {
        addCmBoxCategoryMechine();
        addCmBoxFilter();

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                machineList = initialList();
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            setDataTableMachine(machineList);
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();

    }

    public void fncSearch(KeyEvent event) {
    }

    public void fncAdd(MouseEvent mouseEvent) throws IOException {
        showDialog("add", null);

        setDataTableMachine(initialList());
    }

    void addDataCmBox(ComboBox comboBox, List<String> stringList) {

        ObservableList<String> observableList = FXCollections.observableList(stringList);

        comboBox.setItems(observableList);
    }

    void addCmBoxCategoryMechine() {
        List<MachineCategory> machineCategoryList = machineCategoryService.findAll();

        List<String> stringList = new ArrayList<>();

        for (MachineCategory machineCategory : machineCategoryList) {
            stringList.add(machineCategory.getName());
        }

        addDataCmBox(cmBoxCategoryMachine, stringList);
    }

    void addCmBoxFilter() {
        List<String> stringList = new ArrayList<>();
        stringList.add("BRAND");
        stringList.add("SPEC");

        addDataCmBox(cmBoxFilterType, stringList);
    }

    List<Machine> initialList() {
        return machineService.findALl();
    }


    void setDataTableMachine(List<Machine> machineList) {
        codeColoumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMechienCode()));
        noMcColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachineNumber()));
        brandColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getBrand()));
        specColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getSpec()));
        CategoryColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachineCategory().getName()));
        statusColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getStatus()));

        Callback<TableColumn<Machine, Void>, TableCell<Machine, Void>> cellFactory = new Callback<TableColumn<Machine, Void>, TableCell<Machine, Void>>() {
            @Override
            public TableCell<Machine, Void> call(TableColumn<Machine, Void> param) {
                return new TableCell<>() {
                    public final Button btnEdit = new Button("EDIT");
                    {
                        btnEdit.setOnAction(event -> {
                            Machine machine = getTableView().getItems().get(getIndex());
                            try {
                                System.out.println("Function Edit");
                                showDialog("edit", machine);

                                setDataTableMachine(initialList());

                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        });
                    }

                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            HBox hBox = new HBox(5, btnEdit);
                            setGraphic(hBox);
                            hBox.setAlignment(Pos.CENTER);
                            hBox.setPrefHeight(10);
                        }
                    }
                };
            }
        };

        actionColumn.setCellFactory(cellFactory);

        observableList = FXCollections.observableList(machineList);

        tableMachine.setItems(observableList);

    }

    void showDialog(String title, Machine machine) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuController.class.getResource("/com/anoman/mechinerepair/dialog-masterdata-machine-view.fxml"));
        Parent root = fxmlLoader.load();

        Stage dialogStage = new Stage();
        dialogStage.setScene(new Scene(root));
        DialogMachineController controller = fxmlLoader.getController();
        controller.setTitile(title, machine);
        dialogStage.initStyle(StageStyle.UNDECORATED);
        dialogStage.initModality(Modality.WINDOW_MODAL);
        dialogStage.initOwner(btnAdd.getScene().getWindow());
        dialogStage.showAndWait();
    }


    public void functSearch(MouseEvent mouseEvent) {

        if (cmBoxCategoryMachine.getValue() == null) {
            // all category
            if (cmBoxFilterType.getValue() == null) {
                alertApp.showAlert("warning", "Pilih Satu Jneis Filter By Spec / Brand");
            } else {
                // by type filter spec or brand
                if (tfSearch.getText().isBlank()) {
                    alertApp.showAlert("warning", "masukkan kata kunci terlebih dahulu");
                } else {
                    if (cmBoxFilterType.getValue().equals("BRAND")) {
                        setDataTableMachine(machineService.findByBrand(tfSearch.getText().toUpperCase()));
                    } else if (cmBoxFilterType.getValue().equals("SPEC")) {
                        setDataTableMachine(machineService.findBySpec(tfSearch.getText().toUpperCase()));
                    }
                }
            }
        } else {
            // selected category
            if (cmBoxFilterType.getValue() == null) {
                setDataTableMachine(machineService.findByCategory(cmBoxCategoryMachine.getValue()));
            } else {
                if (tfSearch.getText().isBlank()) {
                    alertApp.showAlert("warning", "masukkan kata kunci terlebih dahulu");
                } else {
                    if (cmBoxFilterType.getValue().equals("BRAND")) {
                        setDataTableMachine(machineService.findByCategoryAndBrand(cmBoxCategoryMachine.getValue(), tfSearch.getText().toUpperCase()));
                    } else if (cmBoxFilterType.getValue().equals("SPEC")) {
                        setDataTableMachine(machineService.findByCategiryAndSpec(cmBoxCategoryMachine.getValue(), tfSearch.getText().toUpperCase()));
                    }
                }
            }
        }

    }

    public void funcRefresh(MouseEvent mouseEvent) {
        cmBoxFilterType.setValue(null);
        cmBoxCategoryMachine.setValue(null);
        setDataTableMachine(machineService.findALl());
    }
}
