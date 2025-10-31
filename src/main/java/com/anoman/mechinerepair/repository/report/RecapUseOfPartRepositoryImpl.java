package com.anoman.mechinerepair.repository.report;

import com.anoman.mechinerepair.commons.*;
import com.anoman.mechinerepair.config.DatabaseConfig;
import com.anoman.mechinerepair.model.review.DetailMachinRepair;
import com.anoman.mechinerepair.model.review.DetailUseOfPart;
import com.anoman.mechinerepair.model.review.UseOfPartRecap;
import com.anoman.mechinerepair.utility.ConvertionMilistoDate;
import lombok.extern.slf4j.Slf4j;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class RecapUseOfPartRepositoryImpl implements RecapUseOfPartRepository{

    @Override
    public List<UseOfPartRecap> findAll(Long from, Long to) {
        List<UseOfPartRecap> list = new ArrayList<>();
        try {
            String query = "SELECT " +
                    "sp.id AS spare_part_id, " +
                    "sp.code AS spare_part_code, " +
                    "sp.part_name AS spare_part_name, " +
                    "u.unit_name AS unit_name, " +
                    "SUM(rup.qty) AS total_used " +
                    "FROM repair_use_part rup " +
                    "JOIN spare_parts sp ON rup.part_id = sp.id " +
                    "JOIN machine_repair mr ON rup.repair_id = mr.id " +
                    "JOIN units u ON u.id = sp.unit_id " +
                    "WHERE CAST(mr.end_date AS UNSIGNED) BETWEEN ? AND ? " +
                    "GROUP BY sp.id, sp.code, sp.part_name " +
                    "ORDER BY total_used DESC ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setLong(1, from);
            preparedStatement.setLong(2, to);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                list.add(UseOfPartRecap.builder()
                        .codePart(resultSet.getString("spare_part_code"))
                        .parName(resultSet.getString("spare_part_name"))
                        .Qty(resultSet.getDouble("total_used"))
                        .unitName(resultSet.getString("unit_name")).build());
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed build recap : " + String.valueOf(e), getClass());
        }

        return list;
    }

    @Override
    public List<DetailUseOfPart> findAllDetailUsePart(String partName, Long start, Long end) {

        MachineTableName machineTableName = new MachineTableName();
        MachineRepairTableName repairTableName = new MachineRepairTableName();
        UseOfPartTableName useOfPartTableName = new UseOfPartTableName();
        UnitTableName unitTableName = new UnitTableName();

        List<DetailUseOfPart> detailUseOfPartList = new ArrayList<>();

        try {
            String query = "SELECT " +
                    "m.*, " +
                    "mc.*, " +
                    "sp.*, " +
                    "u.*, " +
                    "rup.*, " +
                    "mr.* " +
                    "FROM repair_use_part rup " +
                    "JOIN spare_parts sp ON rup.part_id = sp.id " +
                    "JOIN units u ON sp.unit_id = u.id " +
                    "JOIN machine_repair mr ON rup.repair_id = mr.id " +
                    "JOIN machine m ON mr.machine_id = m.id " +
                    "JOIN machine_category mc ON m.category_id = mc.id " +
                    "WHERE " +
                    "sp.part_name = ? " +
                    "AND CAST(mr.end_date AS UNSIGNED) BETWEEN ? AND ? " +
                    "ORDER BY " +
                    "mr.end_date DESC, " +
                    "m.machine_code ASC";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, partName);
            preparedStatement.setLong(2, start);
            preparedStatement.setLong(3, end);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                detailUseOfPartList.add(DetailUseOfPart.builder()
                        .codeRepair(resultSet.getString("mr." + repairTableName.getCodeRepair()))
                        .machineNumber(resultSet.getString("m." + machineTableName.getMachineNumberColumn()))
                        .qty(resultSet.getDouble("rup." + useOfPartTableName.getQtyColumn()))
                        .unitName(resultSet.getString("u." + unitTableName.getUnitName()))
                        .team(resultSet.getString("mr." + repairTableName.getTeamColumn()))
                        .date(String.valueOf(ConvertionMilistoDate.milistoLocalDate(resultSet.getLong("mr." + repairTableName.getStarDateColumn()))) +
                                " s/d " + ConvertionMilistoDate.milistoLocalDate(resultSet.getLong("mr." + repairTableName.getEndDateColumn())))
                        .desc(resultSet.getString("mr." + repairTableName.getDescColumn())).build());
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed get : " + String.valueOf(e), getClass());
        }

        return detailUseOfPartList;
    }

    @Override
    public List<DetailMachinRepair> findAllDetailMachineUsePart(Integer id, Long start, Long end) {

        SparePartTableName partTableName = new SparePartTableName();
        MachineRepairTableName repairTableName = new MachineRepairTableName();
        UseOfPartTableName useOfPartTableName = new UseOfPartTableName();
        UnitTableName unitTableName = new UnitTableName();

        List<DetailMachinRepair> detailMachinRepairList = new ArrayList<>();

        try {
            String query = "SELECT " +
                    "m.*, " +
                    "mc.*, " +
                    "sp.*, " +
                    "u.*, " +
                    "rup.*, " +
                    "mr.* " +
                    "FROM machine_repair mr " +
                    "JOIN repair_use_part rup ON mr.id = rup.repair_id " +
                    "JOIN spare_parts sp ON rup.part_id = sp.id " +
                    "JOIN units u ON sp.unit_id = u.id " +
                    "JOIN machine m ON mr.machine_id = m.id " +
                    "JOIN machine_category mc ON m.category_id = mc.id " +
                    "WHERE " +
                    "m.id = ? " +
                    "AND CAST(mr.end_date AS UNSIGNED) BETWEEN ? AND ? " +
                    "ORDER BY " +
                    "mr.end_date DESC, " +
                    "sp.part_name ASC";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, id);
            preparedStatement.setLong(2, start);
            preparedStatement.setLong(3, end);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                detailMachinRepairList.add(DetailMachinRepair.builder()
                        .codeRepair(resultSet.getString("mr." + repairTableName.getCodeRepair()))
                        .part(resultSet.getString("sp." + partTableName.getName()))
                        .qty(resultSet.getDouble("rup." + useOfPartTableName.getQtyColumn()))
                        .unitName(resultSet.getString("u." + unitTableName.getUnitName()))
                        .date(String.valueOf(ConvertionMilistoDate.milistoLocalDate(resultSet.getLong("mr." + repairTableName.getStarDateColumn()))) +
                                " s/d " + String.valueOf(ConvertionMilistoDate.milistoLocalDate(resultSet.getLong("mr." + repairTableName.getEndDateColumn()))))
                        .team(resultSet.getString("mr." + repairTableName.getTeamColumn()))
                        .desc(resultSet.getString("mr." + repairTableName.getDescColumn()))
                        .build());
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed get :" + String.valueOf(e), getClass());
        }

        return detailMachinRepairList;
    }
}
