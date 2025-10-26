package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.sparepart.SparePart;
import com.anoman.mechinerepair.model.unit.Unit;
import com.anoman.mechinerepair.service.sparepart.SparePartService;
import com.anoman.mechinerepair.service.sparepart.SparePartServiceImpl;
import com.anoman.mechinerepair.service.unit.UnitService;
import com.anoman.mechinerepair.service.unit.UnitServiceImpl;
import com.anoman.mechinerepair.utility.Navigation;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;

import java.util.ArrayList;
import java.util.List;

public class SubMasterSparePartController {
    public TextField tfId;
    public TextField tfCode;
    public TextField tfName;
    public TextArea tfDescription;
    public ComboBox cmbUnit;
    public Button btnDafter;
    public Button btnEdit;
    public Button btnSetEmpty;
    public TextField tfSearch;
    public TableView<SparePart> tableCategoryMachine;
    public TableColumn<SparePart, String> idColoumn;
    public TableColumn<SparePart, String> nameColoumn;
    public TableColumn<SparePart, String> descriptionColumn;
    public TableColumn<SparePart, String> unitColumn;

    UnitService unitService = new UnitServiceImpl();

    SparePartService service = new SparePartServiceImpl();

    List<SparePart> sparePartList = new ArrayList<>();
    ObservableList<SparePart> sparePartObservableList;
    AlertApp alertApp = new AlertApp();

    public void initialize() {
        addDataCmBox();

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                sparePartList = initialList();
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            addDataTable(sparePartList);
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();

        tableCategoryMachine.setRowFactory(param -> {
            TableRow<SparePart> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty()) {
                    SparePart selected = row.getItem();
                    tfId.setText(String.valueOf(selected.getId()));
                    tfCode.setText(selected.getPartCode());
                    tfName.setText(selected.getPartName());
                    tfDescription.setText(selected.getDescription());
                    cmbUnit.setValue(selected.getUnit().getUnitName());
                }
            });
            return  row;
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
            alertApp.showAlert("error", "Kosongkan Textfield ID dan Code");
        } else {

            if (tfName.getText().isBlank()) {
                alertApp.showAlert("error", "Nama Tidak Boleh Kosong");
            } else {
                boolean value = service.register(tfName.getText().toUpperCase(), tfDescription.getText(), cmbUnit.getValue().toString().toUpperCase());

                if (value) {

                    alertApp.showAlert("info", "Berhasil Mendaftarkan Spare Part");

                    addDataTable(initialList());

                    setEmpty();

                } else {
                    alertApp.showAlert("error", "Spare part sudah terdaftar");
                }
            }
        }

    }

    public void fncEdit(ActionEvent actionEvent) {

        if (tfId.getText().isBlank() || tfCode.getText().isBlank()) {
            alertApp.showAlert("error", "Pilih Item yang akan di Edit Terlebih dahulu");
        } else {
            if (tfName.getText().isBlank()) {
                alertApp.showAlert("error", "Nama Tidak Boleh Kosong");
            } else {
                boolean value = service.update(Integer.parseInt(tfId.getText()), tfName.getText().toUpperCase(), tfDescription.getText(), cmbUnit.getValue().toString());

                if (value) {
                    alertApp.showAlert("info", "Berhasil Update Data");

                    addDataTable(initialList());

                    setEmpty();
                } else {
                    alertApp.showAlert("error", "Nama Sudah terdaftar");
                }
            }
        }

    }

    public void fncsetEmptyTf(ActionEvent actionEvent) {
        setEmpty();
    }

    public void fncSearch(KeyEvent event) {

        if (!tfSearch.getText().isEmpty()) {
            sparePartList = service.findByContain(tfSearch.getText().toUpperCase());
            addDataTable(sparePartList);
        } else {
            addDataTable(initialList());
        }
    }

    void addDataCmBox() {
        List<Unit> unitList = unitService.findAll();

        List<String> list = new ArrayList<>();

        for (Unit unit : unitList) {
            list.add(unit.getUnitName());
        }

        ObservableList<String> strings = FXCollections.observableList(list);

        cmbUnit.setItems(strings);

    }

    List<SparePart> initialList() {
        return service.findAll();
    }

    void addDataTable(List<SparePart> list) {
        idColoumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getPartCode()));
        nameColoumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getPartName()));
        descriptionColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getDescription()));
        unitColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getUnit().getUnitName()));

        sparePartObservableList = FXCollections.observableList(list);

        tableCategoryMachine.setItems(sparePartObservableList);
    }

    void nav (KeyEvent evt, javafx.scene.Node node) {

        javafx.scene.Node[] nodes = {tfName, tfDescription};

        Navigation navigation = new Navigation();

        navigation.upDownNav(nodes, node, evt);

    }

    void setEmpty () {
        javafx.scene.control.TextInputControl[] controls = {tfId, tfCode, tfName, tfDescription, tfSearch};

        for (TextInputControl control : controls) {
            control.setText("");
        }

        addDataCmBox();
    }
}
