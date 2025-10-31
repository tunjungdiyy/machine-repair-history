package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import com.anoman.mechinerepair.model.machinerepair.MachineRepair;
import com.anoman.mechinerepair.service.machine.MachineService;
import com.anoman.mechinerepair.service.machine.MachineServiceImpl;
import com.anoman.mechinerepair.service.machinecategory.MachineCategoryService;
import com.anoman.mechinerepair.service.machinecategory.MachineCategoryServiceImpl;
import com.anoman.mechinerepair.service.machinerepair.MachineRepairService;
import com.anoman.mechinerepair.service.machinerepair.MachineRepairServiceImpl;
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

public class ReviewRepairListController {
    public HBox btnClose;
    public ComboBox cmBoxFilter;
    public ComboBox cmboxCategory;
    public TextField tfMachineNumber;
    public DatePicker dateFrom;
    public DatePicker dateTo;
    public HBox btnFilter;
    public TableView<MachineRepair> tableRepair;
    public TableColumn<MachineRepair, String> numberMachineColumn;
    public TableColumn<MachineRepair, String> codeRepairColumn;
    public TableColumn<MachineRepair, String> categoryColumn;
    public TableColumn<MachineRepair, String> brandColumn;
    public TableColumn<MachineRepair, String> repaireDateColumn;
    public TableColumn<MachineRepair, String> teamColumn;
    public TableColumn<MachineRepair, String> descriptionColumn;
    public Button btnExcel;
    public Button btnPdf;

    LocalDate[] localDates = new LocalDate[2];
    Machine machine = new Machine();
    List<MachineRepair> machineRepairs = new ArrayList<>();
    ObservableList<MachineRepair> machineRepairObservableList;

    MachineRepairService machineRepairService = new MachineRepairServiceImpl();
    MachineService machineService  = new MachineServiceImpl();
    ListView<Machine> machineListView = new ListView<>();
    PopupControl popupControl = new PopupControl();

    AlertApp alertApp = new AlertApp();

    public void initialize() {

        setDataCmBoxCategory();
        setDataCmBoxFilter();
        setEnabled();

        machineListView.setOnMouseClicked( event -> {
            Machine selected = machineListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                tfMachineNumber.setText(selected.getMachineNumber());
                machine = selected;

                tfMachineNumber.setText(machine.getMachineNumber());

                popupControl.hide();
            }
        });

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

        cmBoxFilter.setOnAction(event -> {
            String selected = cmBoxFilter.getValue().toString();

            if (selected.equals("SEMUA")) {
                setEnabled();
            } else if (selected.equals("KATEGORI MC")) {
                setEnabled();
                cmboxCategory.setDisable(false);
            } else if (selected.equals("NOMOR MC")) {
                setEnabled();
                tfMachineNumber.setDisable(false);
            }
        });

    }

    public void fncClose(MouseEvent mouseEvent) {
        Stage stage = (Stage) btnClose.getScene().getWindow();
        stage.close();
    }

    public void fncFilter(MouseEvent mouseEvent) {
        if (cmBoxFilter.getValue() == null) {
            alertApp.showAlert("warning", "pilih jenis filter dahulu (Kategori / nomor MC)");
        } else {
            if (dateTo.getValue() == null || dateFrom.getValue() == null) {
                alertApp.showAlert("warning", "Tentukan Periode Data yang ingin Di Cari");
            } else {
                Long from = ConvertionMilistoDate.LocalDateToMilis(dateFrom.getValue());
                Long to = ConvertionMilistoDate.LocalDateToMilis(dateTo.getValue());

                localDates[0] = dateFrom.getValue();
                localDates[1] = dateTo.getValue();
                if (cmBoxFilter.getValue().equals("KATEGORI MC")) {
                    machineRepairs = machineRepairService.findByCategoryMachine(cmboxCategory.getValue().toString().toUpperCase(), from, to);
                    setDataTable(machineRepairs);
                } else if (cmBoxFilter.getValue().equals("NOMOR MC")) {
                    machineRepairs = machineRepairService.findbyMachine(machine, from, to);
                    setDataTable(machineRepairs);
                } else if (cmBoxFilter.getValue().equals("SEMUA")) {
                    machineRepairs = machineRepairService.findAllByDate(from, to);
                    setDataTable(machineRepairs);
                }
            }
        }
    }

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public void fncExportExcel(ActionEvent actionEvent) throws IOException {
        String sheetName = "daftar_perbaikan";
        String[] columnTitle = {"CODE", "NOMOR MC", "KATEGORI MC", "MERK MC", "TANGGAL", "TEAM", "KETERANGAN"};
        List<String[]> data = new ArrayList<>();
        for (MachineRepair machineRepair : machineRepairs) {
            String[] strings = {machineRepair.getCode(), machineRepair.getMachine().getMachineNumber(),
                    machineRepair.getMachine().getMachineCategory().getName(), machineRepair.getMachine().getBrand(),
                    String.valueOf(ConvertionMilistoDate.milistoLocalDate(machineRepair.getStardate())) + " s/d" +
                            String.valueOf(ConvertionMilistoDate.milistoLocalDate(machineRepair.getEndDate())),
                    machineRepair.getTeam(), machineRepair.getDescription()};

            data.add(strings);
        }
        String fileName = "daftar-perbaikan.xlxs";
        String footerCount = "Jumlah Perbaikan";
        String tittleReport = "DAFTAR PERBAIKAN";

        ExporterExcel excel = new ExporterExcel(sheetName, columnTitle, data, fileName, footerCount, tittleReport, localDates[0], localDates[1]);
        excel.fncExcel();
    }

    public void fncEcxporPdf(ActionEvent actionEvent) throws FileNotFoundException {
        String fileName = "list-machine-repair.pdf";
        String titleReposr = "DAFTAR PERBAIKAN MESIN";
        Integer coloumnCount = 7;
        float[] comparationSize = {1f, 1f, 1f, 1f, 2f, 1f, 3f};
        String[] columnTitle = {"CODE", "NOMOR MC", "KATEGORI MC", "MERK MC", "TANGGAL", "TEAM", "KETERANGAN"};
        List<String[]> data = new ArrayList<>();
        String footerCount = "Jumlah Perbaikan";

        for (MachineRepair machineRepair : machineRepairs) {
            String[] strings = {machineRepair.getCode(), machineRepair.getMachine().getMachineNumber(),
            machineRepair.getMachine().getMachineCategory().getName(), machineRepair.getMachine().getBrand(),
            String.valueOf(ConvertionMilistoDate.milistoLocalDate(machineRepair.getStardate())) + " s/d" +
            String.valueOf(ConvertionMilistoDate.milistoLocalDate(machineRepair.getEndDate())),
            machineRepair.getTeam(), machineRepair.getDescription()};

            data.add(strings);
        }

        ExporterPdf exporterPdf = new ExporterPdf(fileName, titleReposr, localDates[0], localDates[1], coloumnCount, comparationSize, columnTitle, data, new Document(PageSize.A4.rotate()), footerCount);
        exporterPdf.fncPdf();
    }

    void setDataCmBox(ComboBox cmBox, List<String> stringList) {
        ObservableList<String> stringObservableList = FXCollections.observableList(stringList);

        cmBox.setItems(stringObservableList);
    }

    void setDataCmBoxFilter() {
        List<String> stringList = new ArrayList<>();
        stringList.add("SEMUA");
        stringList.add("KATEGORI MC");
        stringList.add("NOMOR MC");

        setDataCmBox(cmBoxFilter, stringList);

    }

    void setDataCmBoxCategory() {
        MachineCategoryService machineCategoryService = new MachineCategoryServiceImpl();
        List<MachineCategory> categoryList = machineCategoryService.findAll();

        List<String> stringList = new ArrayList<>();

        for (MachineCategory machineCategory : categoryList) {
            stringList.add(machineCategory.getName());
        }

        setDataCmBox(cmboxCategory, stringList);
    }

    void setEnabled() {
        cmboxCategory.setDisable(true);
        tfMachineNumber.setDisable(true);
    }

    void setDataTable(List<MachineRepair> list) {
        codeRepairColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getCode()));
        numberMachineColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachine().getMachineNumber()));
        categoryColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachine().getMachineCategory().getName()));
        brandColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachine().getBrand()));
        repaireDateColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(
                String.valueOf(ConvertionMilistoDate.milistoLocalDate(param.getValue().getStardate())) + " s.d " +
                        String.valueOf(ConvertionMilistoDate.milistoLocalDate(param.getValue().getEndDate()))
        ));
        teamColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getTeam()));
        descriptionColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getDescription()));

        machineRepairObservableList = FXCollections.observableList(list);

        tableRepair.setItems(machineRepairObservableList);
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
                setText(empty || response == null ? null : response.getMachineNumber());
            }
        });
    }
}
