package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.model.review.DetailMachinRepair;
import com.anoman.mechinerepair.repository.report.RecapUseOfPartRepository;
import com.anoman.mechinerepair.repository.report.RecapUseOfPartRepositoryImpl;
import com.anoman.mechinerepair.service.machine.MachineService;
import com.anoman.mechinerepair.service.machine.MachineServiceImpl;
import com.anoman.mechinerepair.utility.ConvertionMilistoDate;
import com.anoman.mechinerepair.utility.ExporterExcel;
import com.anoman.mechinerepair.utility.ExporterPdf;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Bounds;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReviewListDetailRepairMachineController {
    public HBox btnClose;
    public TextField tfMachineNumber;
    public DatePicker dateFrom;
    public DatePicker dateTo;
    public HBox btnFilter;
    public TableView<DetailMachinRepair> tableRincianRepairMachine;
    public TableColumn<DetailMachinRepair, String> codeRepairColumn;
    public TableColumn<DetailMachinRepair, String> partNameColumn;
    public TableColumn<DetailMachinRepair, String> qtyColumn;
    public TableColumn<DetailMachinRepair, String> unitColumn;
    public TableColumn<DetailMachinRepair, String> dateColumn;
    public TableColumn<DetailMachinRepair, String> teamColumn;
    public TableColumn<DetailMachinRepair, String> descColumn;
    public Button btnExcel;
    public Button btnPdf;

    // for drop down mchine
    MachineService machineService  = new MachineServiceImpl();
    ListView<Machine> machineListView = new ListView<>();
    PopupControl popupControl = new PopupControl();

    Machine machine = new Machine();
    List<DetailMachinRepair> detailMachinRepairList = new ArrayList<>();
    ObservableList<DetailMachinRepair> detailMachinRepairObservableList;
    RecapUseOfPartRepository repository = new RecapUseOfPartRepositoryImpl();

    AlertApp alertApp = new AlertApp();

    public void initialize() {
        machineListView.setOnMouseClicked( event -> {
            Machine selected = machineListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                tfMachineNumber.setText(selected.getMachineNumber() + " ( " + selected.getStatus() + " )");
                machine = selected;

                popupControl.hide();
            }
        });
    }

    public void fncClose(MouseEvent mouseEvent) {
        Stage stage = (Stage) btnClose.getScene().getWindow();
        stage.close();
    }

    public void fncSearchPart(KeyEvent event) {
        popupControl.setAutoHide(true);
        popupControl.setAutoFix(true);
        popupControl.getScene().setRoot(machineListView);

        String input = tfMachineNumber.getText().toUpperCase();

        if (input.isEmpty()) {
            popupControl.hide();
            tfMachineNumber.setText("");
            return;
        }

        List<Machine> filtered = machineService.findAllBynumberContain(tfMachineNumber.getText().toUpperCase());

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
                setText(empty || response == null ? null : response.getMachineNumber() + " ( " + response.getStatus() + " )");
            }
        });
    }

    public void fncFilter(MouseEvent mouseEvent) {
        if (tfMachineNumber.getText().isBlank() || dateFrom.getValue() == null || dateTo.getValue() == null) {
            alertApp.showAlert("warning", "tentukan mesin dan periode yang di cari");
        } else {
            Long start = ConvertionMilistoDate.LocalDateToMilis(dateFrom.getValue());
            Long end = ConvertionMilistoDate.LocalDateToMilis(dateTo.getValue());

            detailMachinRepairList = repository.findAllDetailMachineUsePart(machine.getId(), start, end);

            setDataTable(detailMachinRepairList);
        }
    }

    public void fncExportExcel(ActionEvent actionEvent) throws IOException {
        String sheetName = "rincian-perbaikan-mesin";
        String[] columnTitle = {"CODE PERBAIKAN", "SPARE PART", "PENGGUNAAN", "STUAN", "TANGGAL", "TEAM", "KETERANGAN"};
        List<String[]> data = new ArrayList<>();
        for (DetailMachinRepair detailMachinRepair : detailMachinRepairList) {
            String[] strings = {detailMachinRepair.getCodeRepair(), detailMachinRepair.getPart(), String.valueOf(detailMachinRepair.getQty()), detailMachinRepair.getUnitName(), detailMachinRepair.getDate(), detailMachinRepair.getTeam(), detailMachinRepair.getDesc()};
            data.add(strings);
        }
        String fileName = "detail-perbaikan-mesin-" + machine.getMachineNumber() + ".xlsx";
        String footerCount = "Jumlah Perbaikan";
        String titleReport = "DETAIL PERBAIKAN MESIN " + machine.getMachineNumber() + " (" + machine.getStatus() + ")";
        LocalDate start = dateFrom.getValue();
        LocalDate end = dateTo.getValue();

        ExporterExcel excel = new ExporterExcel(sheetName, columnTitle, data, fileName, footerCount, titleReport, start, end);
        excel.fncExcel();
    }

    public void fncEcxporPdf(ActionEvent actionEvent) throws FileNotFoundException {
        String fileName = "detail-perbaikan-mesin-" + machine.getMachineNumber() + ".pdf";
        String titleReport = "DETAIL PERBAIKAN MESIN " + machine.getMachineNumber() + " (" + machine.getStatus() + ")";
        Integer columnCount = 7;
        float[] comparationSize = {2, 2, 2, 1, 3, 1, 3};
        String[] columnTitle = {"CODE PERBAIKAN", "SPARE PART", "PENGGUNAAN", "STUAN", "TANGGAL", "TEAM", "KETERANGAN"};
        List<String[]> data = new ArrayList<>();
        for (DetailMachinRepair detailMachinRepair : detailMachinRepairList) {
            String[] strings = {detailMachinRepair.getCodeRepair(), detailMachinRepair.getPart(), String.valueOf(detailMachinRepair.getQty()), detailMachinRepair.getUnitName(), detailMachinRepair.getDate(), detailMachinRepair.getTeam(), detailMachinRepair.getDesc()};
            data.add(strings);
        }
        String footerCount = "Jumlah Perbaikan";
        LocalDate start = dateFrom.getValue();
        LocalDate end = dateTo.getValue();

        ExporterPdf pdf = new ExporterPdf(fileName, titleReport, start, end, columnCount, comparationSize, columnTitle, data, new Document(PageSize.A4.rotate()), footerCount);
        pdf.fncPdf();

    }

    void setDataTable(List<DetailMachinRepair> list) {
        codeRepairColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getCodeRepair()));
        partNameColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getPart()));
        qtyColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(String.valueOf(param.getValue().getQty())));
        unitColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getUnitName()));
        dateColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getDate()));
        teamColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getTeam()));
        descColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getDesc()));

        detailMachinRepairObservableList = FXCollections.observableList(list);

        tableRincianRepairMachine.setItems(detailMachinRepairObservableList);
    }
}
