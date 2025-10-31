package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.review.UseOfPartRecap;
import com.anoman.mechinerepair.repository.report.RecapUseOfPartRepository;
import com.anoman.mechinerepair.repository.report.RecapUseOfPartRepositoryImpl;
import com.anoman.mechinerepair.utility.ConvertionMilistoDate;
import com.anoman.mechinerepair.utility.ExporterExcel;
import com.anoman.mechinerepair.utility.ExporterPdf;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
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

public class ReviewUseOfPartRecapController {
    public HBox btnClose;
    public DatePicker dateFrom;
    public DatePicker dateTo;
    public HBox btnSearch;
    public TableView<UseOfPartRecap> tableUsePartRecap;
    public TableColumn<UseOfPartRecap, String> codeColumn;
    public TableColumn<UseOfPartRecap, String> partNameColumn;
    public TableColumn<UseOfPartRecap, String> qtyCoumn;
    public TableColumn<UseOfPartRecap, String> unitColumn;
    public Button btnExcel;
    public Button btnPdf;

    List<UseOfPartRecap> useOfPartRecapList = new ArrayList<>();
    ObservableList<UseOfPartRecap> useOfPartRecapObservableList;

    RecapUseOfPartRepository recapUseOfPartRepository = new RecapUseOfPartRepositoryImpl();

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

    }

    public void fncClose(MouseEvent mouseEvent) {
        Stage stage = (Stage) btnClose.getScene().getWindow();

        stage.close();
    }

    public void fncSearch(MouseEvent mouseEvent) {
        if (dateTo.getValue() == null || dateFrom.getValue() == null) {
            alertApp.showAlert("warning", "Tentukan Periode Penacarian");
        } else {
            Long from = ConvertionMilistoDate.LocalDateToMilis(dateFrom.getValue());
            Long to = ConvertionMilistoDate.LocalDateToMilis(dateTo.getValue());
            useOfPartRecapList = recapUseOfPartRepository.findAll(from, to);

            setDataTable(useOfPartRecapList);
        }
    }

    public void fncExportExcel(ActionEvent actionEvent) throws IOException {
        String sheetName = "recap-penggunaan-part";
        String[] columnTitle = {"CODE", "NAMA", "PEMAKAIAN", "SATUAN"};
        List<String[]> date = new ArrayList<>();
        for (UseOfPartRecap useOfPartRecap : useOfPartRecapList) {
            String[] strings = {useOfPartRecap.getCodePart(), useOfPartRecap.getParName(), String.valueOf(useOfPartRecap.getQty()), useOfPartRecap.getUnitName()};
            date.add(strings);
        }
        String fileName = "rekap-penggunaan-spare-part.xlsx";
        String footerCount = "Jumlah jenis Spare Part";
        String titleReport = "REKAP PENGGUNAAN SPARE PART";
        LocalDate start = dateFrom.getValue();
        LocalDate end = dateTo.getValue();

        ExporterExcel excel = new ExporterExcel(sheetName, columnTitle, date, fileName, footerCount, titleReport, start, end);
        excel.fncExcel();
    }

    public void fncEcxporPdf(ActionEvent actionEvent) throws FileNotFoundException {
        String fileName = "rekap-penggunaan-spare-part.pdf";
        String titleReport = "REKAP PENGGUNAAN SPARE PART";
        Integer columnCount = 4;
        float[] comparationSize = {1f, 2f, 1f, 1f};
        String[] columnTitle = {"CODE", "NAMA", "PEMAKAIAN", "SATUAN"};
        List<String[]> data = new ArrayList<>();
        String footerCount = "Jumlah Jenis Spare Part";
        LocalDate start = dateFrom.getValue();
        LocalDate end = dateTo.getValue();

        for (UseOfPartRecap useOfPartRecap : useOfPartRecapList) {
            String[] strings = {useOfPartRecap.getCodePart(), useOfPartRecap.getParName(), String.valueOf(useOfPartRecap.getQty()), useOfPartRecap.getUnitName()};
            data.add(strings);
        }

        ExporterPdf pdf = new ExporterPdf(fileName, titleReport, start, end, columnCount, comparationSize, columnTitle, data, new Document(PageSize.A4), footerCount);
        pdf.fncPdf();
    }

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    void setDataTable (List<UseOfPartRecap> list) {
        codeColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getCodePart()));
        partNameColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getParName()));
        qtyCoumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(String.valueOf(param.getValue().getQty())));
        unitColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getUnitName()));

        useOfPartRecapObservableList = FXCollections.observableList(list);

        tableUsePartRecap.setItems(useOfPartRecapObservableList);

    }
}
