package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import com.anoman.mechinerepair.service.machinecategory.MachineCategoryService;
import com.anoman.mechinerepair.service.machinecategory.MachineCategoryServiceImpl;
import com.anoman.mechinerepair.utility.Navigation;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;

import java.util.ArrayList;
import java.util.List;

public class SubMenuCategoryMachine {
    public TextField tfId;
    public TextField tfCode;
    public TextField tfName;
    public TextArea tfDescription;
    public Button btnSetEmpty;
    public TextField tfSearch;
    public TableView<MachineCategory> tableCategoryMachine;
    public TableColumn<MachineCategory, String> idColoumn;
    public TableColumn<MachineCategory, String> nameColoumn;
    public TableColumn<MachineCategory, String> descriptionColumn;
    public Button btnEdit;
    public Button btnDafter;

    MachineCategoryService machineCategoryService = new MachineCategoryServiceImpl();

    List<MachineCategory> machineCategoryList = new ArrayList<>();
    ObservableList<MachineCategory> machineCategoryObservableList;

    AlertApp alertApp = new AlertApp();

    public void initialize() {

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                machineCategoryList = initialList();
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            showDataTable(machineCategoryList);
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();

        tableCategoryMachine.setRowFactory(param -> {
            TableRow<MachineCategory> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty()) {
                    MachineCategory selected = row.getItem();
                    tfId.setText(String.valueOf(selected.getId()));
                    tfCode.setText(selected.getCode());
                    tfName.setText(selected.getName());
                    tfDescription.setText(selected.getDescription());
                }
            });
            return row;
        });

    }

    public void navTfNameProduct(KeyEvent event) {
        nav(event, tfName);
    }

    public void navtfDescription(KeyEvent event) {
        nav(event, tfDescription);
    }

    public void fncRegister(ActionEvent actionEvent) {

        if (!tfId.getText().isBlank() || !tfCode.getText().isBlank()) {
            alertApp.showAlert("error", "Kosongkan Textfield ID dan Code Terlebih Dahulu");
        } else {

            if (tfName.getText().isBlank()) {
                alertApp.showAlert("error", "Textfield Nama Tidak Boleh Kosong");
            } else {

                boolean value = machineCategoryService.register(tfName.getText(), tfDescription.getText());

                if (value) {
                    alertApp.showAlert("info", "Berhasil Menyimpan Data");

                    showDataTable(initialList());

                    setEmpty();
                } else {
                    alertApp.showAlert("error", "Nama Kategori Sudah Ada");
                }

            }
        }

    }

    public void fncsetEmptyTf(ActionEvent actionEvent) {
        setEmpty();
    }

    public void fncSearch(KeyEvent event) {
        if (tfSearch.getText().isBlank()) {
            showDataTable(initialList());
        } else {
            showDataTable(machineCategoryService.findByContaint(tfSearch.getText().toUpperCase()));
        }
    }


    public void fncEdit(ActionEvent actionEvent) {

        if (tfId.getText().isBlank() || tfCode.getText().isBlank()) {
            alertApp.showAlert("error", "Pilih Terlebih dahulu Item Yang ingin di Edit dengan tekan data di Table");
        } else {

            if (tfName.getText().isBlank()) {
                alertApp.showAlert("error", "Textfield Nama Tidak Boleh Kosong");
            } else {
                boolean value = machineCategoryService.update(Integer.parseInt(tfId.getText()), tfName.getText(), tfDescription.getText());

                if (value) {
                    alertApp.showAlert("info", "Berhasil Edit Data");

                    showDataTable(initialList());

                    setEmpty();
                } else {
                    alertApp.showAlert("error", "Nama Sudah Terpakai");
                }

            }

        }

    }

    List<MachineCategory> initialList() {
        return machineCategoryService.findAll();
    }

    void showDataTable(List<MachineCategory> list) {
        idColoumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getCode()));
        nameColoumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getName()));
        descriptionColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getDescription()));

        machineCategoryObservableList = FXCollections.observableList(list);

        tableCategoryMachine.setItems(machineCategoryObservableList);

    }

    void setEmpty () {
        javafx.scene.control.TextInputControl[] inputControls = {tfId, tfCode, tfName, tfDescription, tfSearch};

        for (int i = 0; i < inputControls.length; i++) {
            inputControls[i].setText("");
        }
    }

    void nav(KeyEvent evt, Node node) {
        javafx.scene.Node[] nodes = {tfName, tfDescription};

        Navigation navigation = new Navigation();

        navigation.upDownNav(nodes, node, evt);

    }

}
