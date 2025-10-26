package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.model.machinerepair.MachineRepair;
import com.anoman.mechinerepair.model.sparepart.SparePart;
import com.anoman.mechinerepair.model.useofpart.UseOfPart;
import com.anoman.mechinerepair.service.machine.MachineService;
import com.anoman.mechinerepair.service.machine.MachineServiceImpl;
import com.anoman.mechinerepair.service.machinerepair.MachineRepairService;
import com.anoman.mechinerepair.service.machinerepair.MachineRepairServiceImpl;
import com.anoman.mechinerepair.service.sparepart.SparePartService;
import com.anoman.mechinerepair.service.sparepart.SparePartServiceImpl;
import com.anoman.mechinerepair.service.useofpart.UseOfPartService;
import com.anoman.mechinerepair.service.useofpart.UseOfPartServiceImpl;
import com.anoman.mechinerepair.utility.ConvertionMilistoDate;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Bounds;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DialogMachineRepairController {
    public HBox btnCanceled;
    public TextField tfMachineNumber;
    public DatePicker dateStart;
    public DatePicker dateEnd;
    public TextField tfTeam;
    public TextArea tfDescription;
    public TextField tfPartName;
    public TextField tfQty;
    public Label labelUnit;
    public Button btnAddPart;
    public TableView<UseOfPart> tablePartUse;
    public TableColumn<UseOfPart, String> idColumn;
    public TableColumn<UseOfPart, String> nameColumn;
    public TableColumn<UseOfPart, String> qtyColumn;
    public Button btnSave;

    Machine machine = new Machine();
    List<UseOfPart> draftListPart = new ArrayList<>();
    List<SparePart> sparePartList = new ArrayList<>();


    // for drop down mchine
    MachineService machineService  = new MachineServiceImpl();
    ListView<Machine> machineListView = new ListView<>();
    PopupControl popupControl = new PopupControl();

    //for drop down part
    SparePartService sparePartService = new SparePartServiceImpl();
    ListView<SparePart> sparePartListView = new ListView<>();
    PopupControl popupControlPart = new PopupControl();

    // service
    MachineRepairService machineRepairService = new MachineRepairServiceImpl();
    UseOfPartService useOfPartService = new UseOfPartServiceImpl();

    AlertApp alertApp = new AlertApp();

    public void initialize() {
        machineListView.setOnMouseClicked( event -> {
            Machine selected = machineListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                tfMachineNumber.setText(selected.getMachineNumber());
                machine = selected;

                popupControl.hide();
            }
        });

        sparePartListView.setOnMouseClicked( event -> {
            SparePart selected = sparePartListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                tfPartName.setText(selected.getPartName());
                sparePartList.add(selected);
                labelUnit.setText(selected.getUnit().getUnitName());

                popupControlPart.hide();
            }
        });

        dateStart.setConverter(new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate object) {
                return (object != null) ? formatter.format(object) : "";
            }

            @Override
            public LocalDate fromString(String string) {
                return (string != null && !string.isEmpty()) ? LocalDate.parse(string, formatter) : null;
            }
        });

        dateEnd.setConverter(new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate object) {
                return (object != null) ? formatter.format(object) : "";
            }

            @Override
            public LocalDate fromString(String string) {
                return (string != null && !string.isEmpty()) ? LocalDate.parse(string, formatter) : null;
            }
        });
    }

    public void fncExit(MouseEvent mouseEvent) {

        Stage stage = (Stage) btnCanceled.getScene().getWindow();

        stage.close();

    }

    public void fncSearchMachine(KeyEvent event) {
        popupControl.setAutoHide(true);
        popupControl.setAutoFix(true);
        popupControl.getScene().setRoot(machineListView);

        String input = tfMachineNumber.getText().toUpperCase();

        if (input.isEmpty()) {
            popupControl.hide();
            tfMachineNumber.setText("");
            return;
        }

        List<Machine> filtered = machineService.findBynumberContain(tfMachineNumber.getText().toUpperCase());

        if (filtered.isEmpty()) {
            popupControl.hide();
            return;
        }

        machineListView.getItems().setAll(filtered);
        machineListView.setPrefHeight(Math.min(150, filtered.size()) * 30);

        if (!popupControl.isShowing()) {
            Bounds bounds = tfMachineNumber.localToScreen(tfMachineNumber.getBoundsInLocal());
            popupControl.show(tfMachineNumber, bounds.getMinX(), bounds.getMaxY());
        }

        machineListView.setCellFactory(productUpdateAndReadListView -> new ListCell<>() {
            @Override
            protected void updateItem(Machine response, boolean empty) {
                super.updateItem(response, empty);
                setText(empty || response == null ? null : response.getMachineNumber());
            }
        });
    }

    public void fncSearchPart(KeyEvent event) {
        popupControlPart.setAutoHide(true);
        popupControlPart.setAutoFix(true);
        popupControlPart.getScene().setRoot(sparePartListView);

        String input = tfPartName.getText().toUpperCase();

        if (input.isEmpty()) {
            popupControlPart.hide();
            tfPartName.setText("");
            return;
        }

        List<SparePart> filtered = sparePartService.findByContain(tfPartName.getText().toUpperCase());

        if (filtered.isEmpty()) {
            popupControlPart.hide();
            return;
        }

        sparePartListView.getItems().setAll(filtered);
        sparePartListView.setPrefHeight(Math.min(150, filtered.size()) * 30);

        if (!popupControlPart.isShowing()) {
            Bounds bounds = tfPartName.localToScreen(tfPartName.getBoundsInLocal());
            popupControlPart.show(tfPartName, bounds.getMinX(), bounds.getMaxY());
        }

        sparePartListView.setCellFactory(productUpdateAndReadListView -> new ListCell<>() {
            @Override
            protected void updateItem(SparePart response, boolean empty) {
                super.updateItem(response, empty);
                setText(empty || response == null ? null : response.getPartName());
            }
        });
    }

    public void fncUsePart(ActionEvent actionEvent) {

        if (tfPartName.getText().isBlank() || tfQty.getText().isBlank() || !tfQty.getText().matches("\\d*(\\.\\d*)?")) {
            alertApp.showAlert("warning", "Nama Part dan Qty Harus Diisi / Qty harus Angka Untuk Decimal Gunakan Titik Contoh 20.0");
        } else {

            UseOfPart useOfPart = new UseOfPart();
            useOfPart.setSparePart(sparePartList.get(sparePartList.size() - 1));
            useOfPart.setQty(Double.parseDouble(tfQty.getText()));

            draftListPart.add(useOfPart);

            setDataTable();

            tfPartName.setText("");
            tfQty.setText("");
            labelUnit.setText("satuan");
        }
    }

    public void fncSave(ActionEvent actionEvent) {

        if (tfMachineNumber.getText().isBlank() || dateStart.getValue() == null || dateEnd.getValue() == null || tfTeam.getText().isBlank() || tfDescription.getText().isBlank()) {
            alertApp.showAlert("error", "Masukkan No Mc, Tangal perbaikan, Team dan Deskripsi Perbaikan");
        } else {
            Long start = ConvertionMilistoDate.LocalDateToMilis(dateStart.getValue());
            Long end = ConvertionMilistoDate.LocalDateToMilis(dateEnd.getValue());
            MachineRepair machineRepair = machineRepairService.register(machine,start, end, tfTeam.getText().toUpperCase(), tfDescription.getText());

            if (machineRepair.getId() != null) {
                if (!draftListPart.isEmpty()) {

                    for (int i = 0; i < draftListPart.size(); i++) {

                        UseOfPart commit = new UseOfPart();

                        commit.setMachineRepair(machineRepair);
                        commit.setSparePart(draftListPart.get(i).getSparePart());
                        commit.setQty(draftListPart.get(i).getQty());

                        useOfPartService.register(commit.getMachineRepair().getId(), commit.getSparePart().getId(), commit.getQty());

                    }

                    alertApp.showAlert("info", "Berhasil Disimpan");

                    exit();

                } else {

                    alertApp.showAlert("info", "Berhasil Disimpan");

                    exit();
                }
            }
        }

    }

    void setDataTable() {

        idColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(String.valueOf(param.getValue().getSparePart().getId())));
        nameColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getSparePart().getPartName()));
        qtyColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(String.valueOf(param.getValue().getQty())));

        ObservableList<UseOfPart> useOfParts = FXCollections.observableList(draftListPart);

        tablePartUse.setItems(useOfParts);

    }

    void exit () {
        Stage stage = (Stage) btnCanceled.getScene().getWindow();

        stage.close();
    }

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
}
