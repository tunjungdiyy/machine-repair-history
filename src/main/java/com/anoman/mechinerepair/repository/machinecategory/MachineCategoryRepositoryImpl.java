package com.anoman.mechinerepair.repository.machinecategory;

import com.anoman.mechinerepair.commons.MachineCategoryTableName;
import com.anoman.mechinerepair.config.DatabaseConfig;
import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import com.anoman.mechinerepair.shared.MachineCategoryBuilder;
import lombok.extern.slf4j.Slf4j;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class MachineCategoryRepositoryImpl implements MachineCategoryRepository{

    MachineCategoryBuilder builder = new MachineCategoryBuilder();
    MachineCategoryTableName tableName = new MachineCategoryTableName();
    String table = tableName.getTableName();
    String id = tableName.getIdColumn();
    String code = tableName.getCodeColumn();
    String name = tableName.getNameColumn();
    String description = tableName.getDescription();

    @Override
    public void create(MachineCategory machineCategory) {

        try {
            String query = "insert into " + table + " ( " + code + " , " + name + " , " + description + " ) value ( ? , ? , ? )";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, machineCategory.getCode());
            preparedStatement.setString(2, machineCategory.getName().toUpperCase());
            preparedStatement.setString(3, machineCategory.getDescription());

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed create : " + String.valueOf(e), getClass());
        }

    }

    @Override
    public void update(MachineCategory machineCategory) {

        try {
            String query = "update " + table + " set " + name + " = ? , " + description + " = ? where " + id + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, machineCategory.getName().toUpperCase());
            preparedStatement.setString(2, machineCategory.getDescription());
            preparedStatement.setInt(3, machineCategory.getId());

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Update : " + String.valueOf(e), getClass());
        }

    }

    @Override
    public void delete(Integer id) {

        try {
            String query = "delete from " + table + " where " + this.id + " = ?";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, id);

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Delete : " + String.valueOf(e), getClass());
        }

    }

    @Override
    public List<MachineCategory> findAll() {

        List<MachineCategory> machineCategoryList = new ArrayList<>();

        try {
            String query = "select * from " + table;
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineCategoryList.add(builder.machineCategory(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Find All : " + String.valueOf(e), getClass());
        }

        return machineCategoryList;
    }

    @Override
    public List<MachineCategory> findByContaint(String keyword) {
        List<MachineCategory> machineCategoryList = new ArrayList<>();

        try {
            String query = "select * from " + table + " where " + name + " like " + "'%" + keyword + "%'";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineCategoryList.add(builder.machineCategory(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Find By Name Containt : " + String.valueOf(e), getClass());
        }

        return machineCategoryList;
    }

    @Override
    public MachineCategory findByName(String name) {
        MachineCategory machineCategory = new MachineCategory();

        try {
            String query = "select * from " + table + " where " + this.name + " = ?";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, name);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                machineCategory = builder.machineCategory(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Find By Name : " + String.valueOf(e), getClass());
        }

        return machineCategory;
    }

    @Override
    public MachineCategory findByCode(String code) {
        MachineCategory machineCategory = new MachineCategory();

        try {
            String query = "select * from " + table + " where " + this.code + " = ?";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, code);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                machineCategory = builder.machineCategory(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Find By Code : " + String.valueOf(e), getClass());
        }

        return machineCategory;
    }

    @Override
    public MachineCategory findById(Integer id) {
        MachineCategory machineCategory = new MachineCategory();

        try {
            String query = "select * from " + table + " where " + this.id + " = ?";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                machineCategory = builder.machineCategory(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Find By Id : " + String.valueOf(e), getClass());
        }

        return machineCategory;
    }
}
