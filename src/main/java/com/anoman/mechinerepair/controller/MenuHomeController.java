package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import com.anoman.mechinerepair.model.review.MachineRepairReview;
import com.anoman.mechinerepair.repository.review.MachineRepairReviewRepository;
import com.anoman.mechinerepair.repository.review.MachineRepairReviewRepositoryImpl;
import com.anoman.mechinerepair.service.machinecategory.MachineCategoryService;
import com.anoman.mechinerepair.service.machinecategory.MachineCategoryServiceImpl;
import com.anoman.mechinerepair.utility.ConvertionMilistoDate;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MenuHomeController {
    public ComboBox cmboxCategory;
    public ComboBox cmBoxStatus;
    public HBox btnFilter;
    public TableView<MachineRepairReview> tableMachineReview;
    public TableColumn<MachineRepairReview, String> codeColumn;
    public TableColumn<MachineRepairReview, String> numberMachienColumn;
    public TableColumn<MachineRepairReview, String> brandColumn;
    public TableColumn<MachineRepairReview, String> specColumn;
    public TableColumn<MachineRepairReview, String> statusColumn;
    public TableColumn<MachineRepairReview, String> repairCountColumn;
    public HBox btnRefresh;
    public DatePicker datefrom;
    public DatePicker dateTo;

    MachineRepairReviewRepository machineRepairReviewRepository = new MachineRepairReviewRepositoryImpl();
    MachineCategoryService machineCategoryService = new MachineCategoryServiceImpl();

    List<MachineRepairReview> machineRepairReviewList = new ArrayList<>();
    ObservableList<MachineRepairReview> reviewObservableList;

    AlertApp alertApp = new AlertApp();

    public void initialize() {

        setDataCmBoxStatus();
        setDataCmBoxCategory();

        datefrom.setConverter(new StringConverter<LocalDate>() {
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

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                machineRepairReviewList = initiaList();
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            settDataTable(machineRepairReviewList);
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }

    public void fncFilter(MouseEvent mouseEvent) {

        if (cmboxCategory.getValue() == null && cmBoxStatus.getValue() == null) {
            alertApp.showAlert("warning", "Pilih Jenis Fiter Category / Status");
        } else {
            if (datefrom.getValue() == null || dateTo.getValue() == null) {
                alertApp.showAlert("warning", "masukkan tanggal yang ingin di cari");
            } else {
                Long from = ConvertionMilistoDate.LocalDateToMilis(datefrom.getValue());
                Long to = ConvertionMilistoDate.LocalDateToMilis(dateTo.getValue());
                if (cmboxCategory.getValue() != null) {
                    if (cmBoxStatus.getValue() != null) {
                        settDataTable(machineRepairReviewRepository.findByCategoryAndStatus(cmboxCategory.getValue().toString(), cmBoxStatus.getValue().toString(), from, to ));
                    } else {
                        settDataTable(machineRepairReviewRepository.findByCategoryMachine(cmboxCategory.getValue().toString(), from, to));
                    }
                } else {
                    if (cmBoxStatus.getValue() != null) {
                        settDataTable(machineRepairReviewRepository.findbyStatus(cmBoxStatus.getValue().toString(),from ,to ));
                    } else {
                        alertApp.showAlert("warning", "Pilih Jenis Fiter Category / Status");
                    }
                }
            }
        }

    }

    List<MachineRepairReview> initiaList() {
        Long from = ConvertionMilistoDate.LocalDateToMilis(LocalDate.now().minusDays(31));
        Long to = ConvertionMilistoDate.LocalDateToMilis(LocalDate.now());
        return machineRepairReviewRepository.reviewMesin( from, to );
    }

    void settDataTable(List<MachineRepairReview> list) {
        codeColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachine().getMechienCode()));
        numberMachienColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachine().getMachineNumber()));
        brandColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachine().getBrand()));
        specColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachine().getSpec()));
        statusColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachine().getStatus()));
        repairCountColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(String.valueOf(param.getValue().getRepairCount())));

        reviewObservableList = FXCollections.observableList(list);

        tableMachineReview.setItems(reviewObservableList);
    }

    void setdataComboBox(ComboBox cmbox, ObservableList<String> list) {
        cmbox.setItems(list);
    }

    void setDataCmBoxStatus() {
        List<String> list = new ArrayList<>();
        list.add("ACTIVE");
        list.add("NOT-ACTIVE");

        ObservableList observableList = FXCollections.observableList(list);

        setdataComboBox(cmBoxStatus, observableList);
    }

    void setDataCmBoxCategory() {
        List<String> stringList = new ArrayList<>();
        List<MachineCategory> machineCategoryList = machineCategoryService.findAll();

        for (MachineCategory machineCategory : machineCategoryList) {
            stringList.add(machineCategory.getName());
        }

        ObservableList observableList = FXCollections.observableList(stringList);

        setdataComboBox(cmboxCategory, observableList);
    }

    public void fncRefresh(MouseEvent mouseEvent) {

        cmBoxStatus.setValue(null);
        cmboxCategory.setValue(null);
        datefrom.setValue(null);
        dateTo.setValue(null);

        settDataTable(initiaList());

    }

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
}
