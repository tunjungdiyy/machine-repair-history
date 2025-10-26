package com.anoman.mechinerepair.repository.machinerepair;

import com.anoman.mechinerepair.commons.MachineCategoryTableName;
import com.anoman.mechinerepair.commons.MachineRepairTableName;
import com.anoman.mechinerepair.commons.MachineTableName;
import com.anoman.mechinerepair.config.DatabaseConfig;
import com.anoman.mechinerepair.model.machinerepair.MachineRepair;
import com.anoman.mechinerepair.shared.MachineRepairBuilder;
import lombok.extern.slf4j.Slf4j;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class MachineRepairRepositoryImpl implements MachineRepairRepository{

    MachineTableName machineTableName = new MachineTableName();
    MachineCategoryTableName categoryTableName = new MachineCategoryTableName();
    MachineRepairTableName repairTableName = new MachineRepairTableName();

    String table = repairTableName.getTableName();
    String id = repairTableName.getIdColumn();
    String machineId = repairTableName.getMachineIdColumn();
    String code = repairTableName.getCodeRepair();
    String starDate = repairTableName.getStarDateColumn();
    String endDate = repairTableName.getEndDateColumn();
    String team = repairTableName.getTeamColumn();
    String desc = repairTableName.getDescColumn();

    MachineRepairBuilder builder = new MachineRepairBuilder();

    @Override
    public void create(MachineRepair repair) {

        try {
            String query = "insert into " + table + " ( " + machineId + " , " + code + " , " + starDate + " , " +
                    endDate + " , " + team + " , " + desc + " ) value ( ? , ? , ? , ? , ? , ?)";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, repair.getMachine().getId());
            preparedStatement.setString(2, repair.getCode());
            preparedStatement.setLong(3, repair.getStardate());
            preparedStatement.setLong(4, repair.getEndDate());
            preparedStatement.setString(5, repair.getTeam().toUpperCase());
            preparedStatement.setString(6, repair.getDescription());

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Create Machine Repair : " + String.valueOf(e), getClass());
        }

    }

    @Override
    public void update(MachineRepair repair) {

        try {
            String query = "update " + table + " set " + machineId + " = ? , " + starDate + " = ? , " +
                    endDate + " = ? , " + team + " = ? , " + desc + " = ? where " + id + " = ?";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, repair.getMachine().getId());
            preparedStatement.setLong(2, repair.getStardate());
            preparedStatement.setLong(3, repair.getEndDate());
            preparedStatement.setString(4, repair.getTeam().toUpperCase());
            preparedStatement.setString(5, repair.getDescription());
            preparedStatement.setInt(6, repair.getId());

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Update Machine Repair : " + String.valueOf(e), getClass());
        }
    }

    @Override
    public void delete(Integer idDelete) {

        try {
            String query = "delete from " + table + " where " + id + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, idDelete);

            preparedStatement.executeUpdate();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed delete machine repair " + String.valueOf(e), getClass());
        }

    }

    @Override
    public List<MachineRepair> findAll() {
        /**
         * select * from machine_repair
         * join machine on machine.id = machine_repair.machine_id
         * join machine_category on machine_category.id = machine.category_id
         * order by machine_repair.end_date desc;
         */

        List<MachineRepair> machineRepairList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    table + "." + machineId +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " order by " + table + "." + endDate + " desc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineRepairList.add(builder.machineRepair(resultSet));
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed find All : " + String.valueOf(e), getClass());
        }

        return machineRepairList;
    }

    @Override
    public List<MachineRepair> findbyMachine(Integer idMachine, Long fromDate, Long toDate) {
        /**
         * select * from machine_repair
         * join machine on machine.id = machine_repair.machine_id
         * join machine_category on machine_category.id = machine.category_id
         * order by machine_repair.end_date desc;
         */

        List<MachineRepair> machineRepairList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    table + "." + machineId +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = ? " +
                    " and " + table + "." + endDate + " between " + " ? and ? " +
                    " order by " + table + "." + endDate + " desc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, idMachine);
            preparedStatement.setLong(2, fromDate);
            preparedStatement.setLong(3, toDate);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineRepairList.add(builder.machineRepair(resultSet));
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed find by Machine : " + String.valueOf(e), getClass());
        }

        return machineRepairList;
    }

    @Override
    public List<MachineRepair> findByCategoryMechine(String caegoryName, Long fromDate, Long toDate) {
        /**
         * select * from machine_repair
         * join machine on machine.id = machine_repair.machine_id
         * join machine_category on machine_category.id = machine.category_id
         * order by machine_repair.end_date desc;
         */

        List<MachineRepair> machineRepairList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    table + "." + machineId +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + categoryTableName.getTableName() + "." + categoryTableName.getNameColumn() + " = ? " +
                    " and " + table + "." + endDate + " between " + " ? and ? " +
                    " order by " + table + "." + endDate + " desc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, caegoryName.toUpperCase());
            preparedStatement.setLong(2, fromDate);
            preparedStatement.setLong(3, toDate);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineRepairList.add(builder.machineRepair(resultSet));
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed find by Category : " + String.valueOf(e), getClass());
        }

        return machineRepairList;
    }

    @Override
    public List<MachineRepair> findAllByDate(Long fromDate, Long toDate) {
        /**
         * select * from machine_repair
         * join machine on machine.id = machine_repair.machine_id
         * join machine_category on machine_category.id = machine.category_id
         * order by machine_repair.end_date desc;
         */

        List<MachineRepair> machineRepairList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    table + "." + machineId +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + table + "." + endDate + " between " + " ? and ? " +
                    " order by " + table + "." + endDate + " desc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setLong(1, fromDate);
            preparedStatement.setLong(2, toDate);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineRepairList.add(builder.machineRepair(resultSet));
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed find by Date : " + String.valueOf(e), getClass());
        }

        return machineRepairList;
    }

    @Override
    public MachineRepair findById(Integer idMachineepair) {
        MachineRepair machineRepair = new MachineRepair();

        try {
            String query = "select * from " + table +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    table + "." + machineId +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + table + "." + id + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, idMachineepair);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                machineRepair = builder.machineRepair(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find By Id : " + String.valueOf(e), getClass());
        }


        return machineRepair;
    }

    @Override
    public MachineRepair findByCode(String code) {
        MachineRepair machineRepair = new MachineRepair();

        try {
            String query = "select * from " + table +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    table + "." + machineId +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + table + "." + this.code + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, code);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                machineRepair = builder.machineRepair(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed find By Code : " + String.valueOf(e), getClass());
        }


        return machineRepair;
    }

    @Override
    public List<MachineRepair> findByMachineNumberContain(String keyword, Long fromdate, Long toDate) {
        /**
         * select * from machine_repair
         * join machine on machine.id = machine_repair.machine_id
         * join machine_category on machine_category.id = machine.category_id
         * order by machine_repair.end_date desc;
         */

        List<MachineRepair> machineRepairList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    table + "." + machineId +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + machineTableName.getTableName() + "." + machineTableName.getMachineNumberColumn() + " like " + "'%" + keyword + "%'" +
                    " and " + table + "." + endDate + " between " + " ? and ? " +
                    " order by " + table + "." + endDate + " desc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setLong(1, fromdate);
            preparedStatement.setLong(2, toDate);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineRepairList.add(builder.machineRepair(resultSet));
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed find by Machine : " + String.valueOf(e), getClass());
        }

        return machineRepairList;
    }

    @Override
    public List<MachineRepair> findBycategoryMachineContain(String keyword, Long fromdate, Long toDate) {
        /**
         * select * from machine_repair
         * join machine on machine.id = machine_repair.machine_id
         * join machine_category on machine_category.id = machine.category_id
         * order by machine_repair.end_date desc;
         */

        List<MachineRepair> machineRepairList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + machineTableName.getTableName() + " on " +
                    machineTableName.getTableName() + "." + machineTableName.getIdColumn() + " = " +
                    table + "." + machineId +
                    " join " + categoryTableName.getTableName() + " on " +
                    categoryTableName.getTableName() + "." + categoryTableName.getIdColumn() + " = " +
                    machineTableName.getTableName() + "." + machineTableName.getCategoryIdColumn() +
                    " where " + categoryTableName.getTableName() + "." + categoryTableName.getNameColumn() + " like " + "'%" + keyword + "%'" +
                    " and " + table + "." + endDate + " between " + " ? and ? " +
                    " order by " + table + "." + endDate + " desc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setLong(1, fromdate);
            preparedStatement.setLong(2, toDate);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineRepairList.add(builder.machineRepair(resultSet));
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed find by Category : " + String.valueOf(e), getClass());
        }

        return machineRepairList;
    }
}
