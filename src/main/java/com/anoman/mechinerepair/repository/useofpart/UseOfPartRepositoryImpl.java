package com.anoman.mechinerepair.repository.useofpart;

import com.anoman.mechinerepair.commons.*;
import com.anoman.mechinerepair.config.DatabaseConfig;
import com.anoman.mechinerepair.model.useofpart.UseOfPart;
import com.anoman.mechinerepair.shared.UseOfPartBuilder;
import lombok.extern.slf4j.Slf4j;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class UseOfPartRepositoryImpl implements UseOfPartRepository{

    MachineRepairTableName repairTableName = new MachineRepairTableName();
    SparePartTableName partTableName = new SparePartTableName();
    MachineTableName machineTableName = new MachineTableName();
    UnitTableName unitTableName = new UnitTableName();
    MachineCategoryTableName categoryTableName = new MachineCategoryTableName();

    UseOfPartBuilder builder = new UseOfPartBuilder();

    UseOfPartTableName use = new UseOfPartTableName();
    String table = use.getTableName();
    String id = use.getIdColumn();
    String code = use.getCodeColumn();
    String repairId = use.getRepairIdColumn();
    String partId = use.getPartIdColumn();
    String qty = use.getQtyColumn();

    @Override
    public void create(UseOfPart useOfPart) {

        try {
            String query = "insert into " + table + " ( " + code + " , " + repairId + " , " +
                    partId + " , " + qty + " ) value ( ? , ? , ? , ? )";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, useOfPart.getCode());
            preparedStatement.setInt(2, useOfPart.getMachineRepair().getId());
            preparedStatement.setInt(3, useOfPart.getSparePart().getId());
            preparedStatement.setDouble(4, useOfPart.getQty());

            preparedStatement.executeUpdate();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("Failed create use of part : " + String.valueOf(e), getClass());
        }

    }

    @Override
    public void delete(Integer idRepair) {

        try {
            String query = "delete from " + table + " where " + repairId + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, idRepair);

            preparedStatement.executeUpdate();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed delete : " + String.valueOf(e), getClass());
        }

    }

    @Override
    public List<UseOfPart> findAll() {
        /**
         * select * from repair_use_part
         * join machine_repair on repair_use_part.repair_id = machine_repair.id
         * join spare_parts on spare_parts.id = repair_use_part.part_id;
         */

        List<UseOfPart> useOfPartList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + repairTableName.getTableName() + " on " +
                    repairTableName.getTableName() + "." + repairTableName.getIdColumn() + " = " +
                    table + "." + repairId +
                    " join " + partTableName.getTableName() + " on " +
                    partTableName.getTableName() + "." + partTableName.getId() + " = " +
                    table + "." + partId +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    repairTableName.getTableName() + "." + repairTableName.getMachineIdColumn() +
                    " join " + unitTableName.getTableName() + " on " +
                    unitTableName.getTableName() + "." + unitTableName.getIdColumn() + " = " +
                    partTableName.getTableName() + "." + partTableName.getUnitId() +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn()
                    + " order by " + repairTableName.getTableName() + "." + repairTableName.getEndDateColumn() + " desc ";

            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                useOfPartList.add(builder.useOfPart(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find All : " + String.valueOf(e), getClass());
        }

        return useOfPartList;
    }

    @Override
    public List<UseOfPart> findByIdRepair(Integer idRepair) {
        /**
         * select * from repair_use_part
         * join machine_repair on repair_use_part.repair_id = machine_repair.id
         * join spare_parts on spare_parts.id = repair_use_part.part_id;
         */

        List<UseOfPart> useOfPartList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + repairTableName.getTableName() + " on " +
                    repairTableName.getTableName() + "." + repairTableName.getIdColumn() + " = " +
                    table + "." + repairId +
                    " join " + partTableName.getTableName() + " on " +
                    partTableName.getTableName() + "." + partTableName.getId() + " = " +
                    table + "." + partId +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    repairTableName.getTableName() + "." + repairTableName.getMachineIdColumn() +
                    " join " + unitTableName.getTableName() + " on " +
                    unitTableName.getTableName() + "." + unitTableName.getIdColumn() + " = " +
                    partTableName.getTableName() + "." + partTableName.getUnitId() +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + repairTableName.getTableName() + "." + repairTableName.getIdColumn() + " = ? "
                    + " order by " + repairTableName.getTableName() + "." + repairTableName.getEndDateColumn() + " desc ";

            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, idRepair);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                useOfPartList.add(builder.useOfPart(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find All : " + String.valueOf(e), getClass());
        }

        return useOfPartList;
    }

    @Override
    public List<UseOfPart> findByDateRepair(Long from, Long to) {
        /**
         * select * from repair_use_part
         * join machine_repair on repair_use_part.repair_id = machine_repair.id
         * join spare_parts on spare_parts.id = repair_use_part.part_id;
         */

        List<UseOfPart> useOfPartList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + repairTableName.getTableName() + " on " +
                    repairTableName.getTableName() + "." + repairTableName.getIdColumn() + " = " +
                    table + "." + repairId +
                    " join " + partTableName.getTableName() + " on " +
                    partTableName.getTableName() + "." + partTableName.getId() + " = " +
                    table + "." + partId +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    repairTableName.getTableName() + "." + repairTableName.getMachineIdColumn() +
                    " join " + unitTableName.getTableName() + " on " +
                    unitTableName.getTableName() + "." + unitTableName.getIdColumn() + " = " +
                    partTableName.getTableName() + "." + partTableName.getUnitId() +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + repairTableName.getTableName() + "." + repairTableName.getEndDateColumn() + " between ? and ? "
                    + " order by " + repairTableName.getTableName() + "." + repairTableName.getEndDateColumn() + " desc ";

            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setLong(1, from);
            preparedStatement.setLong(2, to);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                useOfPartList.add(builder.useOfPart(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find by date : " + String.valueOf(e), getClass());
        }

        return useOfPartList;
    }

    @Override
    public List<UseOfPart> findByPartAndDate(String partName, Long from, Long to) {
        /**
         * select * from repair_use_part
         * join machine_repair on repair_use_part.repair_id = machine_repair.id
         * join spare_parts on spare_parts.id = repair_use_part.part_id;
         */

        List<UseOfPart> useOfPartList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + repairTableName.getTableName() + " on " +
                    repairTableName.getTableName() + "." + repairTableName.getIdColumn() + " = " +
                    table + "." + repairId +
                    " join " + partTableName.getTableName() + " on " +
                    partTableName.getTableName() + "." + partTableName.getId() + " = " +
                    table + "." + partId +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    repairTableName.getTableName() + "." + repairTableName.getMachineIdColumn() +
                    " join " + unitTableName.getTableName() + " on " +
                    unitTableName.getTableName() + "." + unitTableName.getIdColumn() + " = " +
                    partTableName.getTableName() + "." + partTableName.getUnitId() +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + partTableName.getTableName() + "." + partTableName.getName() + " = ? "
                    + " and "+ repairTableName.getTableName() + "." + repairTableName.getEndDateColumn() + " between ? and ? "
                    + " order by " + repairTableName.getTableName() + "." + repairTableName.getEndDateColumn() + " desc ";

            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, partName);
            preparedStatement.setLong(2, from);
            preparedStatement.setLong(3, to);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                useOfPartList.add(builder.useOfPart(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find by date : " + String.valueOf(e), getClass());
        }

        return useOfPartList;
    }

    @Override
    public List<UseOfPart> findByPartContainAndDate(String keyword, Long from, Long to) {
        /**
         * select * from repair_use_part
         * join machine_repair on repair_use_part.repair_id = machine_repair.id
         * join spare_parts on spare_parts.id = repair_use_part.part_id;
         */

        List<UseOfPart> useOfPartList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + repairTableName.getTableName() + " on " +
                    repairTableName.getTableName() + "." + repairTableName.getIdColumn() + " = " +
                    table + "." + repairId +
                    " join " + partTableName.getTableName() + " on " +
                    partTableName.getTableName() + "." + partTableName.getId() + " = " +
                    table + "." + partId +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    repairTableName.getTableName() + "." + repairTableName.getMachineIdColumn() +
                    " join " + unitTableName.getTableName() + " on " +
                    unitTableName.getTableName() + "." + unitTableName.getIdColumn() + " = " +
                    partTableName.getTableName() + "." + partTableName.getUnitId() +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + partTableName.getTableName() + "." + partTableName.getName() + " like " + "'%" + keyword.toUpperCase() + "%'"
                    + " and "+ repairTableName.getTableName() + "." + repairTableName.getEndDateColumn() + " between ? and ? "
                    + " order by " + repairTableName.getTableName() + "." + repairTableName.getEndDateColumn() + " desc ";

            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setLong(1, from);
            preparedStatement.setLong(2, to);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                useOfPartList.add(builder.useOfPart(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find by date : " + String.valueOf(e), getClass());
        }

        return useOfPartList;
    }
}
