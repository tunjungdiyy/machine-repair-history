package com.anoman.mechinerepair.repository.machine;

import com.anoman.mechinerepair.commons.MachineCategoryTableName;
import com.anoman.mechinerepair.commons.MachineTableName;
import com.anoman.mechinerepair.config.DatabaseConfig;
import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.shared.MachineBuilder;
import lombok.extern.slf4j.Slf4j;

import javax.crypto.Mac;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class MachineRepositoryImpl implements MachineRepository{

    MachineTableName tableName = new MachineTableName();
    String table  = tableName.getTableName();
    String id = tableName.getIdColumn();
    String categoryId = tableName.getCategoryIdColumn();
    String code = tableName.getMachineCodeColumn();
    String number = tableName.getMachineNumberColumn();
    String brand = tableName.getBrandColumn();
    String spec = tableName.getSpecColumn();
    String status = tableName.getStatusColumn();

    MachineCategoryTableName categoryTableName = new MachineCategoryTableName();

    MachineBuilder builder = new MachineBuilder();

    @Override
    public void create(Machine machine) {

        try {
            String query = "insert into " + table + " ( " + categoryId + " , " + code + " , " + number + " , " +
                    brand + " , " + spec + " , " + status + " ) value ( ? , ? , ? , ? , ? , ? )";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, machine.getMachineCategory().getId());
            preparedStatement.setString(2, machine.getMechienCode());
            preparedStatement.setString(3, machine.getMachineNumber().toUpperCase());
            preparedStatement.setString(4, machine.getBrand().toUpperCase());
            preparedStatement.setString(5, machine.getSpec());
            preparedStatement.setString(6, "ACTIVE".toUpperCase());

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed create machine : " + String.valueOf(e), getClass());
        }

    }

    @Override
    public void update(Machine machine) {

        try {
            String query = "update " + table + " set " + categoryId + " = ? , " + number + " = ? , " +
            brand + " = ? , " + spec + " = ? , " + status + " = ? where " + id + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, machine.getMachineCategory().getId());
            preparedStatement.setString(2, machine.getMachineNumber().toUpperCase());
            preparedStatement.setString(3, machine.getBrand().toUpperCase());
            preparedStatement.setString(4, machine.getSpec());
            preparedStatement.setString(5, machine.getStatus().toUpperCase());
            preparedStatement.setInt(6, machine.getId());

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed update machine : " + String.valueOf(e), getClass());
        }

    }

    @Override
    public void delete(Integer id) {
        try {
            String query = "delete from " + table + " where " + this.id + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, id);

            preparedStatement.executeUpdate();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed Delete machine : " + String.valueOf(e), getClass());
        }
    }

    @Override
    public List<Machine> findAll() {
        List<Machine> machineList = new ArrayList<>();
        /**
         * select * from machine
         * join machine_category on machine_category.id = machine.category_id;
         */
        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId + " order by " + table + "." + number + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineList.add(builder.machine(resultSet));
            }
            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find All : " + String.valueOf(e), getClass());
        }

        return machineList;
    }

    @Override
    public List<Machine> findByBrand(String keyword) {
        List<Machine> machineList = new ArrayList<>();
        /**
         * select * from machine
         * join machine_category on machine_category.id = machine.category_id;
         */
        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId +
                    " where " + table + "." + brand + " like " + "'%" + keyword.toUpperCase() + "%'" +
                    " order by " + table + "." + number + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineList.add(builder.machine(resultSet));
            }
            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find brand : " + String.valueOf(e), getClass());
        }

        return machineList;
    }

    @Override
    public List<Machine> findBySpec(String keyword) {
        List<Machine> machineList = new ArrayList<>();
        /**
         * select * from machine
         * join machine_category on machine_category.id = machine.category_id;
         */
        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId +
                    " where " + table + "." + spec + " like " + "'%" + keyword.toUpperCase() + "%'" +
                    " order by " + table + "." + number + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineList.add(builder.machine(resultSet));
            }
            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find by Spec : " + String.valueOf(e), getClass());
        }

        return machineList;
    }

    @Override
    public List<Machine> findByCategory(String categoryName) {
        List<Machine> machineList = new ArrayList<>();
        /**
         * select * from machine
         * join machine_category on machine_category.id = machine.category_id;
         */
        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId +
                    " where " + categoryTableName.getTableName() + "." + categoryTableName.getNameColumn() + " = ? " +
                    " order by " + table + "." + number + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, categoryName.toUpperCase());
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineList.add(builder.machine(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find by Category : " + String.valueOf(e), getClass());
        }

        return machineList;
    }

    @Override
    public List<Machine> findbyCategoryAndBrand(String categoryName, String keyword) {
        List<Machine> machineList = new ArrayList<>();
        /**
         * select * from machine
         * join machine_category on machine_category.id = machine.category_id;
         */
        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId +
                    " where " + table + "." + brand + " like " + "'%" + keyword.toUpperCase() + "%'" + " and " +
                    categoryTableName.getTableName() + "." + categoryTableName.getNameColumn() + " = ? " +
                    " order by " + table + "." + number + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, categoryName.toUpperCase());
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineList.add(builder.machine(resultSet));
            }
            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find category and brand : " + String.valueOf(e), getClass());
        }

        return machineList;
    }

    @Override
    public List<Machine> findByCategoryAndSpec(String categoryName, String keyword) {
        List<Machine> machineList = new ArrayList<>();
        /**
         * select * from machine
         * join machine_category on machine_category.id = machine.category_id;
         */
        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId +
                    " where " + table + "." + spec + " like " + "'%" + keyword.toUpperCase() + "%'" + " and " +
                    categoryTableName.getTableName() + "." + categoryTableName.getNameColumn() + " = ? " +
                    " order by " + table + "." + number + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, categoryName.toUpperCase());
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineList.add(builder.machine(resultSet));
            }
            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find category and spec : " + String.valueOf(e), getClass());
        }

        return machineList;
    }

    @Override
    public List<Machine> findByCategoryAndStatus(String categoryName, String status) {
        List<Machine> machineList = new ArrayList<>();
        /**
         * select * from machine
         * join machine_category on machine_category.id = machine.category_id;
         */
        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId +
                    " where " + categoryTableName.getTableName() + "." + categoryTableName.getNameColumn() + " = ? and " +
                    table + "." + this.status + " = ? " +
                    " order by " + table + "." + number + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, categoryName.toUpperCase());
            preparedStatement.setString(2, status.toUpperCase());
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineList.add(builder.machine(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find by Category And Status : " + String.valueOf(e), getClass());
        }

        return machineList;
    }

    @Override
    public Machine findByID(Integer idMachine) {
        Machine machine = new Machine();

        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId + " where " + table + "." + id + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, idMachine);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()){
                machine = builder.machine(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find machine by ID : " + String.valueOf(e), getClass());
        }

        return machine;
    }

    @Override
    public List<Machine> findByNumberMcContain(String keyword) {
        List<Machine> machineList = new ArrayList<>();
        /**
         * select * from machine
         * join machine_category on machine_category.id = machine.category_id;
         */
        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId +
                    " where " + table + "." + number + " like " + "'%" + keyword.toUpperCase() + "%'" +
                    " and " + table + "." + this.status + " = 'ACTIVE' " +
                    " order by " + table + "." + number + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineList.add(builder.machine(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find by Number mc Contain : " + String.valueOf(e), getClass());
        }

        return machineList;
    }

    @Override
    public List<Machine> findbyStatus(String status) {
        List<Machine> machineList = new ArrayList<>();
        /**
         * select * from machine
         * join machine_category on machine_category.id = machine.category_id;
         */
        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId +
                    " where " + table + "." + this.status + " = ? " +
                    " order by " + table + "." + number + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, status.toUpperCase());
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineList.add(builder.machine(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find by Status : " + String.valueOf(e), getClass());
        }

        return machineList;
    }

    @Override
    public List<Machine> findAllByNumberMcContain(String keyword) {
        List<Machine> machineList = new ArrayList<>();
        /**
         * select * from machine
         * join machine_category on machine_category.id = machine.category_id;
         */
        try {
            String query = "select * from " + table + " join " +
                    categoryTableName.getTableName() + " on " + categoryTableName.getTableName() + "." +
                    categoryTableName.getIdColumn() + " = " + table + "." + categoryId +
                    " where " + table + "." + number + " like " + "'%" + keyword.toUpperCase() + "%'" +
                    " order by " + table + "." + number + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineList.add(builder.machine(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find by Number mc Contain : " + String.valueOf(e), getClass());
        }

        return machineList;
    }
}
