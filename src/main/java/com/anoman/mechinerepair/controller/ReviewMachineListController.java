package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import com.anoman.mechinerepair.repository.machine.MachineRepository;
import com.anoman.mechinerepair.repository.machine.MachineRepositoryImpl;
import com.anoman.mechinerepair.repository.machinecategory.MachineCategoryRepository;
import com.anoman.mechinerepair.repository.machinecategory.MachineCategoryRepositoryImpl;
import com.anoman.mechinerepair.utility.ExporterExcel;
import com.anoman.mechinerepair.utility.ExporterPdf;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReviewMachineListController {
    public HBox btnClose;
    public ComboBox cmBoxCategory;
    public ComboBox cmBoxStatus;
    public HBox btnFilter;
    public TableView<Machine> tableMachine;
    public TableColumn<Machine, String> codeColumn;
    public TableColumn<Machine, String> numberMachineColumn;
    public TableColumn<Machine, String> brandColumn;
    public TableColumn<Machine, String> specColumn;
    public TableColumn<Machine, String> statusColumn;
    public Button btnPdf;
    public Button btnExcel;

    AlertApp alertApp = new AlertApp();

    List<Machine> machineList = new ArrayList<>();

    ObservableList<Machine> machineObservableList;
    MachineRepository machineRepository = new MachineRepositoryImpl();
    MachineCategoryRepository machineCategoryRepository = new MachineCategoryRepositoryImpl();

    public void initialize() {
        setDataCmBoxStatus();
        setDataCmBoxCategory();
    }

    public void fncFilter(MouseEvent mouseEvent) {
        if (cmBoxStatus.getValue() == null || cmBoxCategory.getValue() == null) {
            alertApp.showAlert("warning", "pilih data category dan status mesin yang akan dicari");
        } else {
            if (cmBoxCategory.getValue().equals("SEMUA")) {
                if (cmBoxStatus.getValue().equals("SEMUA")) {
                    machineList = machineRepository.findAll();
                    setDataTable(machineList);
                } else {
                    machineList = machineRepository.findbyStatus(cmBoxStatus.getValue().toString().toUpperCase());
                    setDataTable(machineList);
                }
            } else {
                if (cmBoxStatus.getValue().equals("SEMUA")) {
                    machineList = machineRepository.findByCategory(cmBoxCategory.getValue().toString().toUpperCase());
                    setDataTable(machineList);
                } else {
                    machineList = machineRepository.findByCategoryAndStatus(cmBoxCategory.getValue().toString().toUpperCase(), cmBoxStatus.getValue().toString().toUpperCase());
                    setDataTable(machineList);
                }
            }
        }
    }

    public void fncEcxporPdf(ActionEvent actionEvent) throws FileNotFoundException {

        String fileName = "list-machine.pdf";
        String titleReport = "DAFTAR MESIN";
        Integer columnCount = 6;
        float[] comparationSize = {1f, 1f ,2f, 2f, 2f, 1f};
        String[] columnTitle = {"CODE","KATEGORI" ,"NOMOR MC", "MERK", "SPESIFIKASI", "STATUS"};
        List<String[]> data = new ArrayList<>();
        String footerCount = "Jumlah Mesin";

        for (Machine machine : machineList) {
            String[] strings = {machine.getMechienCode(),machine.getMachineCategory().getName() ,machine.getMachineNumber(), machine.getBrand(), machine.getSpec(), machine.getStatus()};
            data.add(strings);
        }

        ExporterPdf exporterPdf = new ExporterPdf(fileName, titleReport, null, null, columnCount, comparationSize, columnTitle, data, new Document(PageSize.A4.rotate()), footerCount);

        exporterPdf.fncPdf();

    }

    public void fncExportExcel(ActionEvent actionEvent) throws IOException {
        String sheetName = "daftar-mesin";
        String[] columnTitle = {"CODE","KATEGORI" ,"NOMOR MC", "MERK", "SPESIFIKASI", "STATUS"};
        List<String[]> data = new ArrayList<>();
        for (Machine machine : machineList) {
            String[] strings = {machine.getMechienCode(),machine.getMachineCategory().getName() ,machine.getMachineNumber(), machine.getBrand(), machine.getSpec(), machine.getStatus()};
            data.add(strings);
        }
        String filename = "daftar-mesin.xlsx";
        String footerCount = "Jumlah Mesin";
        String tittleReport = "DAFTAR MESIN";

        ExporterExcel exporterExcel = new ExporterExcel(sheetName, columnTitle, data, filename, footerCount, tittleReport, null, null);

        exporterExcel.fncExcel();

    }

    public void fncClose(MouseEvent mouseEvent) {
        Stage stage = (Stage) btnClose.getScene().getWindow();
        stage.close();
    }

    void setDataCmBox(ComboBox cmBox, List<String> strings) {
        ObservableList<String> observableList = FXCollections.observableList(strings);

        cmBox.setItems(observableList);
    }

    void setDataCmBoxStatus() {
        List<String> list = new ArrayList<>();
        list.add("SEMUA");
        list.add("ACTIVE");
        list.add("NOT-ACTIVE");

        setDataCmBox(cmBoxStatus, list);
    }

    void setDataCmBoxCategory() {
        List<MachineCategory> machineCategoryList = machineCategoryRepository.findAll();
        List<String> stringList = new ArrayList<>();

        stringList.add("SEMUA");
        for (MachineCategory machineCategory : machineCategoryList) {
            stringList.add(machineCategory.getName());
        }

        setDataCmBox(cmBoxCategory,stringList);

    }

    void setDataTable(List<Machine> machineList) {
        codeColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMechienCode()));
        numberMachineColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachineNumber()));
        brandColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getBrand()));
        specColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getSpec()));
        statusColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getStatus()));

        machineObservableList = FXCollections.observableList(machineList);

        tableMachine.setItems(machineObservableList);
    }
}
