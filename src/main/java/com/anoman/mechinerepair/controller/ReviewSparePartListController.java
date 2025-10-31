package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.sparepart.SparePart;
import com.anoman.mechinerepair.repository.sparepart.SparePartRepository;
import com.anoman.mechinerepair.service.sparepart.SparePartService;
import com.anoman.mechinerepair.service.sparepart.SparePartServiceImpl;
import com.anoman.mechinerepair.utility.ExporterExcel;
import com.anoman.mechinerepair.utility.ExporterPdf;
import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReviewSparePartListController {

    public HBox btnClose;
    public TableView<SparePart> tablePart;
    public TableColumn<SparePart, String> codeColumn;
    public TableColumn<SparePart, String> partNameColumn;
    public TableColumn<SparePart, String> descriptionColumn;
    public TableColumn<SparePart, String> unitColumn;
    public Button btnExcel;
    public Button btnPdf;

    List<SparePart> sparePartList = new ArrayList<>();
    ObservableList<SparePart> observableList;

    SparePartService sparePartService = new SparePartServiceImpl();

    public void initialize() {

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                sparePartList = sparePartService.findAll();
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            setDataTable(sparePartList);
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();

    }

    public void fncClose(MouseEvent mouseEvent) {
        Stage stage = (Stage) btnClose.getScene().getWindow();
        stage.close();
    }

    public void fncEcxporPdf(ActionEvent actionEvent) throws FileNotFoundException {
        String fileName = "list-spare-part.pdf";
        String titleReport = "DAFTAR SPARE PART";
        Integer columnCount = 4;
        float[] comparationSize = {1f, 2f, 3f, 1f};
        String[] compTitle = {"CODE", "NAMA", "KETERANGAN", "STATUS"};
        List<String[]> data = new ArrayList<>();
        String footerCount = "Jumlah Spare Spare";

        for (SparePart sparePart : sparePartList) {
            String[] strings = {sparePart.getPartCode(), sparePart.getPartName(), sparePart.getDescription(), sparePart.getUnit().getUnitName()};
            data.add(strings);
        }

        ExporterPdf exporterPdf = new ExporterPdf(fileName, titleReport, null, null, columnCount, comparationSize, compTitle, data, new Document(PageSize.A4), footerCount);
        exporterPdf.fncPdf();
    }

    public void fncExportExcel(ActionEvent actionEvent) throws IOException {
        String sheetName = "daftar-sparepart";
        String[] columnTitle = {"CODE", "NAMA", "KETERANGAN", "SATUAN"};
        List<String[]> data = new ArrayList<>();
        for (SparePart sparePart : sparePartList) {
            String[] strings = {sparePart.getPartCode(), sparePart.getPartName(), sparePart.getDescription(), sparePart.getUnit().getUnitName()};
            data.add(strings);
        }
        String fileName = "daftar-spare-part.xlsx";
        String footerCount = "Jumlah Spare Part";
        String titleReport = "DAFTAR SPARE PART";

        ExporterExcel exporterExcel = new ExporterExcel(sheetName, columnTitle, data, fileName, footerCount, titleReport, null, null);
        exporterExcel.fncExcel();
    }

    void setDataTable(List<SparePart> partList) {
        codeColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getPartCode()));
        partNameColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getPartName()));
        descriptionColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getDescription()));
        unitColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getUnit().getUnitName()));

        observableList = FXCollections.observableList(partList);

        tablePart.setItems(observableList);
    }
}
