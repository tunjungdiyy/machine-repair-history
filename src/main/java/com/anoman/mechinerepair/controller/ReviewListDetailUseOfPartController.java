package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.review.DetailUseOfPart;
import com.anoman.mechinerepair.model.sparepart.SparePart;
import com.anoman.mechinerepair.repository.report.RecapUseOfPartRepository;
import com.anoman.mechinerepair.repository.report.RecapUseOfPartRepositoryImpl;
import com.anoman.mechinerepair.service.sparepart.SparePartService;
import com.anoman.mechinerepair.service.sparepart.SparePartServiceImpl;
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
import javafx.util.StringConverter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ReviewListDetailUseOfPartController {
    public HBox btnClose;
    public TextField tfPart;
    public DatePicker dateFrom;
    public DatePicker dateTo;
    public HBox btnFilter;
    public TableView<DetailUseOfPart> tableRecap;
    public Button btnExcel;
    public Button btnPdf;
    public TableColumn<DetailUseOfPart, String> codeRepairColumn;
    public TableColumn<DetailUseOfPart, String> numberMachineColumn;
    public TableColumn<DetailUseOfPart, String> qtyColumn;
    public TableColumn<DetailUseOfPart, String> unitColumn;
    public TableColumn<DetailUseOfPart, String> dateColumn;
    public TableColumn<DetailUseOfPart, String> teamColumn;
    public TableColumn<DetailUseOfPart, String> descColumn;


    //for drop down part
    SparePartService sparePartService = new SparePartServiceImpl();
    ListView<SparePart> sparePartListView = new ListView<>();
    PopupControl popupControlPart = new PopupControl();
    SparePart part = new SparePart();

    List<DetailUseOfPart> detailUseOfPartList = new ArrayList<>();
    ObservableList<DetailUseOfPart> detailUseOfPartObservableList;
    RecapUseOfPartRepository repository = new RecapUseOfPartRepositoryImpl();

    AlertApp alertApp = new AlertApp();

    public void initialize() {
        dateFrom.setConverter(new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate object) {
                return (object != null) ? formatter.format(object) : "";
            }

            @Override
            public LocalDate fromString(String string) {
                return (string != null && !string.isEmpty()) ? LocalDate.parse(string, formatter) : null;
            }
        });

        dateTo.setConverter(new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate object) {
                return (object != null) ? formatter.format(object) : "";
            }

            @Override
            public LocalDate fromString(String string) {
                return (string != null && !string.isEmpty()) ? LocalDate.parse(string, formatter) : null;
            }
        });

        sparePartListView.setOnMouseClicked( event -> {
            SparePart selected = sparePartListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                tfPart.setText(selected.getPartName());

                part = selected;

                popupControlPart.hide();
            }
        });
    }

    public void fncClose(MouseEvent mouseEvent) {
        Stage stage = (Stage) btnClose.getScene().getWindow();

        stage.close();
    }

    public void fncSearchPart(KeyEvent event) {
        popupControlPart.setAutoHide(true);
        popupControlPart.setAutoFix(true);
        popupControlPart.getScene().setRoot(sparePartListView);

        String input = tfPart.getText().toUpperCase();

        if (input.isEmpty()) {
            popupControlPart.hide();
            tfPart.setText("");
            return;
        }

        List<SparePart> filtered = sparePartService.findByContain(tfPart.getText().toUpperCase());

        if (filtered.isEmpty()) {
            popupControlPart.hide();
            return;
        }

        sparePartListView.getItems().setAll(filtered);
        sparePartListView.setPrefHeight(Math.min(150, filtered.size()) * 30);

        if (!popupControlPart.isShowing()) {
            Bounds bounds = tfPart.localToScreen(tfPart.getBoundsInLocal());
            popupControlPart.show(tfPart, bounds.getMinX(), bounds.getMaxY());
        }

        sparePartListView.setCellFactory(productUpdateAndReadListView -> new ListCell<>() {
            @Override
            protected void updateItem(SparePart response, boolean empty) {
                super.updateItem(response, empty);
                setText(empty || response == null ? null : response.getPartName());
            }
        });
    }

    public void fncFilter(MouseEvent mouseEvent) {
        if (tfPart.getText().isBlank() || dateFrom.getValue() == null || dateTo.getValue() == null) {
            alertApp.showAlert("warning", "Tentukan Nama Part dan Periode Tertentu");
        } else {
            Long start = ConvertionMilistoDate.LocalDateToMilis(dateFrom.getValue());
            Long end = ConvertionMilistoDate.LocalDateToMilis(dateTo.getValue());
            detailUseOfPartList = repository.findAllDetailUsePart(part.getPartName(), start, end);

            setDataTable(detailUseOfPartList);
        }
    }

    public void fncExportExcel(ActionEvent actionEvent) throws IOException {
        String sheetName = "detail-penggunaan-part";
        String[] columnTitle = {"CODE PERBAIKAN", "NOMOR MC", "PENGGUNAAN", "SATUAN", "TANGGAL", "TEAM", "KETERANGAN"};
        List<String[]> data = new ArrayList<>();
        for (DetailUseOfPart detailUseOfPart : detailUseOfPartList) {
            String[] strings = {detailUseOfPart.getCodeRepair(), detailUseOfPart.getMachineNumber(), String.valueOf(detailUseOfPart.getQty()), detailUseOfPart.getUnitName(), detailUseOfPart.getDate(), detailUseOfPart.getTeam(), detailUseOfPart.getDesc()};
            data.add(strings);
        }
        String fileName = "detail-penggunaan-part-" + part.getPartName() + ".xlsx";
        String footerCount = "Jumlah Perbaikan";
        String titleReport = "DETAIL PENGGUNAAN PART " + part.getPartName();
        LocalDate start = dateFrom.getValue();
        LocalDate end = dateTo.getValue();

        ExporterExcel excel = new ExporterExcel(sheetName, columnTitle, data, fileName, footerCount, titleReport, start, end);
        excel.fncExcel();

    }

    public void fncEcxporPdf(ActionEvent actionEvent) throws FileNotFoundException {
        String fileName = "detail-penggunaan-part-" + part.getPartName() + ".pdf";
        String titleReport = "DETAIL PENGGUNAAN SPARE PART " + part.getPartName();
        Integer columnCount = 7;
        float[] comparationSize = {2, 2, 2, 1, 3, 1, 3};
        String[] columnTitle = {"CODE PERBAIKAN", "NOMOR MC", "PENGGUNAAN", "SATUAN", "TANGGAL", "TEAM", "KETERANGAN"};
        List<String[]> data = new ArrayList<>();
        for (DetailUseOfPart detailUseOfPart : detailUseOfPartList) {
            String[] strings = {detailUseOfPart.getCodeRepair(), detailUseOfPart.getMachineNumber(), String.valueOf(detailUseOfPart.getQty()), detailUseOfPart.getUnitName(), detailUseOfPart.getDate(), detailUseOfPart.getTeam(), detailUseOfPart.getDesc()};
            data.add(strings);
        }
        String footerCount = "Jumlah Perbaikan";
        LocalDate start = dateFrom.getValue();
        LocalDate end = dateTo.getValue();

        ExporterPdf pdf = new ExporterPdf(fileName, titleReport, start, end, columnCount,comparationSize, columnTitle, data, new Document(PageSize.A4.rotate()), footerCount);
        pdf.fncPdf();

    }

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    void setDataTable(List<DetailUseOfPart> list) {
        codeRepairColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getCodeRepair()));
        numberMachineColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachineNumber()));
        qtyColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(String.valueOf(param.getValue().getQty())));
        unitColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getUnitName()));
        dateColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getDate()));
        teamColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getTeam()));
        descColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getDesc()));

        detailUseOfPartObservableList = FXCollections.observableList(list);

        tableRecap.setItems(detailUseOfPartObservableList);
    }
}
