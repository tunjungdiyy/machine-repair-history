package com.anoman.mechinerepair.controller;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import com.anoman.mechinerepair.service.machine.MachineService;
import com.anoman.mechinerepair.service.machine.MachineServiceImpl;
import com.anoman.mechinerepair.service.machinecategory.MachineCategoryService;
import com.anoman.mechinerepair.service.machinecategory.MachineCategoryServiceImpl;
import com.anoman.mechinerepair.utility.Navigation;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class DialogMachineController {
    public Label titleLable;
    public HBox btnCanceled;
    public TextField tfId;
    public TextField tfCode;
    public TextField tfBrand;
    public TextField tfMechineNumber;
    public TextField tfSpecMachine;
    public ComboBox cmBoxStatus;
    public ComboBox cmBoxCategory;
    public Button btnSave;

    MachineCategoryService machineCategoryService = new MachineCategoryServiceImpl();

    MachineService machineService = new MachineServiceImpl();

    AlertApp alertApp = new AlertApp();


    public void initialize() {
        addCmBoxCategoryMechine();
        addCmBoxStatus();
    }

    public void fncExit(MouseEvent mouseEvent) {
        closeDialog();
    }

    public void navBrand(KeyEvent event) {
        nav(tfBrand, event);
    }

    public void navmachineNumber(KeyEvent event) {
        nav(tfMechineNumber, event);
    }

    public void navSpec(KeyEvent event) {
        nav(tfSpecMachine, event);
    }

    public void fncSave(ActionEvent actionEvent) {

        if (titleLable.getText().equals("FORM TAMBAH DATA")) {
            // save
            if (tfMechineNumber.getText().isBlank()) {
                alertApp.showAlert("error", "Nomor Mesin Tidak Boleh Kosong");
            } else {

                if (cmBoxCategory.getValue() == null) {
                    alertApp.showAlert("warning", "Pilih Terlebih Dahulu Category Mesin");
                }

                boolean value = machineService.register(cmBoxCategory.getValue().toString(), tfMechineNumber.getText(), tfBrand.getText(), tfSpecMachine.getText());

                if (value) {
                    alertApp.showAlert("info", "Berhasil Tambah Data");
                    closeDialog();
                } else {
                    alertApp.showAlert("error", "Terjadi Kesalahan");
                }
            }
        } else if (titleLable.getText().equals("FORM EDIT DATA")) {
            // edit
            if (tfMechineNumber.getText().isBlank()) {
                alertApp.showAlert("error", "Nomor Mesin Tidak Boleh Kosong");
            } else {
                boolean value = machineService.update(cmBoxCategory.getValue().toString(), tfMechineNumber.getText(), tfBrand.getText(), tfSpecMachine.getText(), cmBoxStatus.getValue().toString(), Integer.parseInt(tfId.getText()));

                if (value) {
                    alertApp.showAlert("info", "Berhasil Edit Data");
                    closeDialog();
                } else {
                    alertApp.showAlert("error", "Terjadi Kesalahan");
                }
            }
        }

    }

    public void setTitile(String title, Machine machine) {

        if (title.equals("add")) {
            titleLable.setText("FORM TAMBAH DATA");
            cmBoxStatus.setValue("ACTIVE");
            cmBoxStatus.setDisable(true);

        } else if (title.equals("edit")) {
            titleLable.setText("FORM EDIT DATA");
            tfId.setText(String.valueOf(machine.getId()));
            tfCode.setText(machine.getMechienCode());
            tfMechineNumber.setText(machine.getMachineNumber());
            tfBrand.setText(machine.getBrand());
            tfSpecMachine.setText(machine.getSpec());
            cmBoxCategory.setValue(machine.getMachineCategory().getName());
            cmBoxStatus.setValue(machine.getStatus());
            cmBoxStatus.setDisable(false);
        }

    }

    void addDataCmBox(ComboBox comboBox, List<String> stringList) {

        ObservableList<String> observableList = FXCollections.observableList(stringList);

        comboBox.setItems(observableList);
    }

    void addCmBoxCategoryMechine() {
        List<MachineCategory> machineCategoryList = machineCategoryService.findAll();

        List<String> stringList = new ArrayList<>();

        for (MachineCategory machineCategory : machineCategoryList) {
            stringList.add(machineCategory.getName());
        }

        addDataCmBox(cmBoxCategory, stringList);
    }

    void addCmBoxStatus() {
        List<String> stringList = new ArrayList<>();
        stringList.add("ACTIVE");
        stringList.add("NOT-ACTIVE");

        addDataCmBox(cmBoxStatus, stringList);
    }

    void closeDialog() {
        Stage stage = (Stage) btnCanceled.getScene().getWindow();
        stage.close();
    }

    void nav (javafx.scene.Node node, KeyEvent event) {
        javafx.scene.Node[] nodes = {tfBrand, tfMechineNumber, tfSpecMachine};

        Navigation navigation = new Navigation();
        navigation.upDownNav(nodes, node, event);
    }
}
