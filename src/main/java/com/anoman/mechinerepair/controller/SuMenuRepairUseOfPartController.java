package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.useofpart.UseOfPart;
import com.anoman.mechinerepair.service.useofpart.UseOfPartService;
import com.anoman.mechinerepair.service.useofpart.UseOfPartServiceImpl;
import com.anoman.mechinerepair.utility.ConvertionMilistoDate;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class SuMenuRepairUseOfPartController {
    public DatePicker dateFrom;
    public DatePicker dateTo;
    public TextField tfSearch;
    public HBox btnSearch;
    public HBox btnRefresh;
    public TableView<UseOfPart> tableUseOfPart;
    public TableColumn<UseOfPart, String> codeUseOfPartColumn;
    public TableColumn<UseOfPart, String> codeRepairColumn;
    public TableColumn<UseOfPart, String> machineNumberColumn;
    public TableColumn<UseOfPart, String> repairDateColumn;
    public TableColumn<UseOfPart, String> partNameColumn;
    public TableColumn<UseOfPart, String> qtyColumn;
    public TableColumn<UseOfPart, String> unitColumn;

    UseOfPartService useOfPartService = new UseOfPartServiceImpl();

    List<UseOfPart> useOfPartList = new ArrayList<>();
    ObservableList<UseOfPart> useOfPartObservableList;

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

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                useOfPartList = initialist();
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            setDataTable(useOfPartList);
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();

    }

    public void functSearch(MouseEvent mouseEvent) {

        if (dateFrom.getValue() == null || dateTo.getValue() == null) {
            alertApp.showAlert("error", "masukkan rentang tanggal pencarian terlebih dahulu");
        } else {

            Long from = ConvertionMilistoDate.LocalDateToMilis(dateFrom.getValue());
            Long to = ConvertionMilistoDate.LocalDateToMilis(dateTo.getValue());

            if (tfSearch.getText().isBlank()) {
                setDataTable(useOfPartService.findByDate(from, to));
            } else {
                setDataTable(useOfPartService.findByPartContainAndDate(tfSearch.getText(), from, to));
            }
        }

    }

    public void funcRefresh(MouseEvent mouseEvent) {
        setDataTable(initialist());
        dateFrom.setValue(null);
        dateTo.setValue(null);
        tfSearch.setText("");
    }

    List<UseOfPart> initialist() {
        return useOfPartService.findByDate(ConvertionMilistoDate.LocalDateToMilis(LocalDate.now().minusDays(31)), ConvertionMilistoDate.LocalDateToMilis(LocalDate.now()));
    }

    void setDataTable(List<UseOfPart> list) {
        codeUseOfPartColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getCode()));
        codeRepairColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachineRepair().getCode()));
        machineNumberColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getMachineRepair().getMachine().getMachineNumber()));
        repairDateColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(
                String.valueOf(ConvertionMilistoDate.milistoLocalDate(param.getValue().getMachineRepair().getStardate())) + " s/d " +
                        ConvertionMilistoDate.milistoLocalDate(param.getValue().getMachineRepair().getEndDate())
        ));
        partNameColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getSparePart().getPartName()));
        qtyColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(String.valueOf(param.getValue().getQty())));
        unitColumn.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().getSparePart().getUnit().getUnitName()));

        useOfPartObservableList = FXCollections.observableList(list);

        tableUseOfPart.setItems(useOfPartObservableList);
    }

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");


}
