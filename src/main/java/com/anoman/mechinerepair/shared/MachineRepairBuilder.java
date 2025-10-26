package com.anoman.mechinerepair.shared;

import com.anoman.mechinerepair.commons.MachineRepairTableName;
import com.anoman.mechinerepair.model.machinerepair.MachineRepair;
import lombok.extern.slf4j.Slf4j;

import java.sql.ResultSet;
import java.sql.SQLException;

@Slf4j
public class MachineRepairBuilder {

    MachineBuilder machineBuilder = new MachineBuilder();
    MachineRepairTableName tableName = new MachineRepairTableName();

    String table = tableName.getTableName() + ".";
    String id = tableName.getIdColumn();
    String machineId = tableName.getMachineIdColumn();
    String code = tableName.getCodeRepair();
    String startDate = tableName.getStarDateColumn();
    String endDate = tableName.getEndDateColumn();
    String team = tableName.getTeamColumn();
    String desc = tableName.getDescColumn();

    public MachineRepair machineRepair(ResultSet resultSet) {
        MachineRepair machineRepair = new MachineRepair();

        try {
            machineRepair.setId(resultSet.getInt(table + id));
            machineRepair.setMachine(machineBuilder.machine(resultSet));
            machineRepair.setCode(resultSet.getString(table + code));
            machineRepair.setStardate(resultSet.getLong(table + startDate));
            machineRepair.setEndDate(resultSet.getLong(table + endDate));
            machineRepair.setTeam(resultSet.getString(table + team));
            machineRepair.setDescription(resultSet.getString(table + desc));
        } catch (SQLException e) {
            log.error("Failed Build Machine Repair", getClass());
        }

        return machineRepair;
    }

}
