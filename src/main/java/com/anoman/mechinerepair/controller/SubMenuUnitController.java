package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.unit.Unit;
import com.anoman.mechinerepair.service.unit.UnitService;
import com.anoman.mechinerepair.service.unit.UnitServiceImpl;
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

public class SubMenuUnitController {
    public TextField tfId;
    public TextField tfCode;
    public TextField tfName;
    public TextArea tfDescription;
    public Button btnDafter;
    public Button btnEdit;
    public Button btnSetEmpty;
    public TextField tfSearch;
    public TableView<Unit> tableUnit;
    public TableColumn<Unit, String> idColoumn;
    public TableColumn<Unit, String> nameColoumn;
    public TableColumn<Unit, String> descriptionColumn;

    UnitService unitService = new UnitServiceImpl();

    List<Unit> unitList = new ArrayList<>();
    ObservableList<Unit> unitObservableList;

    AlertApp alertApp = new AlertApp();

    public void initialize() {

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                unitList = initialist();
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            showDataTable(unitList);
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();

        tableUnit.setRowFactory(param -> {
            TableRow<Unit> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty()) {
                    Unit selected = row.getItem();
                    tfId.setText(String.valueOf(selected.getId()));
                    tfCode.setText(selected.getCode());
                    tfName.setText(selected.getUnitName());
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
            alertApp.showAlert("error", "Kosongkan Textfiel ID dan Code");
        } else {
            if (tfName.getText().isBlank()) {
                alertApp.showAlert("error", "Nama Tidak Boleh Kosong");
            } else {

                boolean value = unitService.register(tfName.getText().toUpperCase(), tfDescription.getText());

                if (value) {

                    alertApp.showAlert("info", "Berhasil Menyimpan Data");

                    showDataTable(initialist());

                    setEmpty();

                } else {
                    alertApp.showAlert("error", "Nama Sudah Terdartar");
                }
            }
        }

    }

    public void fncEdit(ActionEvent actionEvent) {
        if (tfId.getText().isBlank() || tfCode.getText().isBlank()) {
            alertApp.showAlert("error", "Pilih Data Yang Akan Diedit Terlebih Dahulu");
        } else {

            if (tfName.getText().isBlank()) {
                alertApp.showAlert("error", "Nama Tidak Boleh Kosong");
            } else {
                boolean value = unitService.update(Integer.parseInt(tfId.getText()), tfName.getText().toUpperCase(), tfDescription.getText());

                if (value) {

                    alertApp.showAlert("info", "Berhasil Edit Data");

                    showDataTable(initialist());

                    setEmpty();
                    
                } else {
                    alertApp.showAlert("error", "Nama telah Terdaftar");
                }
            }

        }
    }

    public void fncsetEmptyTf(ActionEvent actionEvent) {
        setEmpty();
    }

    public void fncSearch(KeyEvent event) {
        if (tfSearch.getText().isBlank()) {
            showDataTable(initialist());
        } else {
            showDataTable(unitService.findByContain(tfSearch.getText().toUpperCase()));
        }
    }

    List<Unit> initialist() {
        return unitService.findAll();
    }

    void showDataTable(List<Unit> list) {
        idColoumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getCode()));
        nameColoumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getUnitName()));
        descriptionColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getDescription()));

        unitObservableList = FXCollections.observableList(list);

        tableUnit.setItems(unitObservableList);
    }

    void setEmpty() {
        javafx.scene.control.TextInputControl[] inputControls = {tfId, tfCode, tfName, tfDescription, tfSearch};

        for (int i = 0; i < inputControls.length; i++) {
            inputControls[i].setText("");
        }
    }

    void nav(KeyEvent event, Node node) {
        javafx.scene.Node[] nodes = {tfName, tfDescription};

        Navigation navigation = new Navigation();

        navigation.upDownNav(nodes, node, event);
    }


}
