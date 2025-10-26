package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.model.machinerepair.MachineRepair;
import com.anoman.mechinerepair.service.machinerepair.MachineRepairService;
import com.anoman.mechinerepair.service.machinerepair.MachineRepairServiceImpl;
import com.anoman.mechinerepair.service.useofpart.UseOfPartService;
import com.anoman.mechinerepair.service.useofpart.UseOfPartServiceImpl;
import com.anoman.mechinerepair.utility.ConvertionMilistoDate;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Callback;
import javafx.util.StringConverter;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class SubMenuRepairMachineRepairController {
    public ComboBox cmboxFilter;
    public DatePicker dateFrom;
    public DatePicker dateTo;
    public TextField tfSearch;
    public HBox btnSearch;
    public HBox btnRefresh;
    public HBox btnAdd;
    public TableView<MachineRepair> tableMachineRepair;
    public TableColumn<MachineRepair, String> codeColoumn;
    public TableColumn<MachineRepair, String> noMcColumn;
    public TableColumn<MachineRepair, String> starColumn;
    public TableColumn<MachineRepair, String> endColumn;
    public TableColumn<MachineRepair, String> teamColumn;
    public TableColumn<MachineRepair, String> descColumn;
    public TableColumn<MachineRepair, Void> actionColumn;

    MachineRepairService machineRepairService = new MachineRepairServiceImpl();
    UseOfPartService useOfPartService = new UseOfPartServiceImpl();

    List<MachineRepair> machineRepairList = new ArrayList<>();
    ObservableList<MachineRepair> machineRepairObservableList;

    AlertApp alertApp = new AlertApp();


    public void initialize() {
        addDataCmBox();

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

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                machineRepairList = initialList();
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            addDataTable(machineRepairList);
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();

    }

    public void functSearch(MouseEvent mouseEvent) {

        if (cmboxFilter.getValue() == null || dateFrom.getValue().toString().isBlank() || dateTo.getValue().toString().isBlank() ) {
            alertApp.showAlert("error", "Pilih Filter dan masukkan tanggal rentang terlebih dahulu");
        } else {
            LocalDate from = dateFrom.getValue();
            LocalDate to = dateTo.getValue();
            if (cmboxFilter.getValue().equals("ALL")) {
                addDataTable(machineRepairService.findAllByDate(ConvertionMilistoDate.LocalDateToMilis(from), ConvertionMilistoDate.LocalDateToMilis(to)));
            } else if (cmboxFilter.getValue().equals("KATEGORI")) {
                addDataTable(machineRepairService.findByCategoryMachineContain(tfSearch.getText().toUpperCase(), ConvertionMilistoDate.LocalDateToMilis(from), ConvertionMilistoDate.LocalDateToMilis(to)));
            } else if (cmboxFilter.getValue().equals("NOMOR MESIN")) {
                addDataTable(machineRepairService.findByNumberMachineContain(tfSearch.getText().toUpperCase(), ConvertionMilistoDate.LocalDateToMilis(from), ConvertionMilistoDate.LocalDateToMilis(to)));
            } else {
                alertApp.showAlert("error","Terjadi Kesalahana");
            }
        }

    }

    public void funcRefresh(MouseEvent mouseEvent) {
        addDataTable(initialList());

        cmboxFilter.setValue(null);
        dateFrom.setValue(null);
        dateTo.setValue(null);
    }

    public void fncAdd(MouseEvent mouseEvent) throws IOException {
        showDialog();

        addDataTable(initialList());
    }

    void addDataCmBox() {
        List<String> stringList = new ArrayList<>();
        stringList.add("ALL");
        stringList.add("KATEGORI");
        stringList.add("NOMOR MESIN");

        ObservableList<String> strings = FXCollections.observableList(stringList);

        cmboxFilter.setItems(strings);
    }

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    List<MachineRepair> initialList() {
        return machineRepairService.findAllByDate(ConvertionMilistoDate.LocalDateToMilis(LocalDate.now().minusDays(31)), ConvertionMilistoDate.LocalDateToMilis(LocalDate.now()));
    }

    void addDataTable(List<MachineRepair> machineRepairList) {

        codeColoumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getCode()));
        noMcColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachine().getMachineNumber()));
        starColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(String.valueOf(ConvertionMilistoDate.milistoLocalDate(param.getValue().getStardate()))));
        endColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(String.valueOf(ConvertionMilistoDate.milistoLocalDate(param.getValue().getEndDate()))));
        teamColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getTeam()));
        descColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getDescription()));

        Callback<TableColumn<MachineRepair, Void>, TableCell<MachineRepair, Void>> cellFactory = new Callback<TableColumn<MachineRepair, Void>, TableCell<MachineRepair, Void>>() {
            @Override
            public TableCell<MachineRepair, Void> call(TableColumn<MachineRepair, Void> param) {
                return new TableCell<>() {
                    public final Button btnDelete = new Button("DELETE");
                    {
                        btnDelete.setOnAction(event -> {
                            boolean act = alertApp.showAlert("confirm", "Yakin Menghapus Data ?");
                            if (act) {
                                MachineRepair machineRepair = getTableView().getItems().get(getIndex());
                                try {
                                    if (useOfPartService.findByIdRepair(machineRepair.getId()).size() == 0) {
                                        // repair without use part
                                        machineRepairService.delete(machineRepair.getId());
                                    } else {
                                        //repair with use part
                                        boolean value = useOfPartService.delete(machineRepair.getId());
                                        if (value) {
                                            machineRepairService.delete(machineRepair.getId());
                                        }

                                    }

                                    addDataTable(initialList());
                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }

                            }
                        });
                    }

                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            HBox hBox = new HBox(5, btnDelete);
                            setGraphic(hBox);
                            hBox.setAlignment(Pos.CENTER);
                            hBox.setPrefHeight(10);
                        }
                    }
                };
            }
        };

        actionColumn.setCellFactory(cellFactory);

        machineRepairObservableList = FXCollections.observableList(machineRepairList);

        tableMachineRepair.setItems(machineRepairObservableList);
    }

    void showDialog() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuController.class.getResource("/com/anoman/mechinerepair/dialog-repari-machinerepair-view.fxml"));
        Parent root = fxmlLoader.load();

        Stage dialogStage = new Stage();
        dialogStage.setScene(new Scene(root));
        DialogMachineRepairController controller = fxmlLoader.getController();
        dialogStage.initStyle(StageStyle.UNDECORATED);
        dialogStage.initModality(Modality.WINDOW_MODAL);
        dialogStage.initOwner(btnAdd.getScene().getWindow());
        dialogStage.showAndWait();
    }
}
