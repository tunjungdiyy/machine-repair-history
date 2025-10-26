package com.anoman.mechinerepair.shared;

import com.anoman.mechinerepair.commons.MachineTableName;
import com.anoman.mechinerepair.model.machine.Machine;
import lombok.extern.slf4j.Slf4j;

import java.sql.ResultSet;
import java.sql.SQLException;

@Slf4j
public class MachineBuilder {

    MachineCategoryBuilder categoryBuilder = new MachineCategoryBuilder();

    MachineTableName tableName = new MachineTableName();
    String table = tableName.getTableName() + ".";
    String id = tableName.getIdColumn();
    String idCategory = tableName.getCategoryIdColumn();
    String code = tableName.getMachineCodeColumn();
    String number = tableName.getMachineNumberColumn();
    String brand = tableName.getBrandColumn();
    String spec = tableName.getSpecColumn();
    String status = tableName.getStatusColumn();

    String joinAlias = "m.";

    public Machine machine(ResultSet resultSet) {
        Machine machine = new Machine();
        try {
            machine.setId(resultSet.getInt(table + id));
            machine.setMachineCategory(categoryBuilder.machineCategory(resultSet));
            machine.setMechienCode(resultSet.getString(table + code));
            machine.setMachineNumber(resultSet.getString(table + number));
            machine.setBrand(resultSet.getString(table + brand));
            machine.setSpec(resultSet.getString(table + spec));
            machine.setStatus(resultSet.getString(table + status));
        } catch (SQLException e) {
            log.error("failed build machine", getClass());
        }

        return machine;
    }

    public Machine machineAlias(ResultSet resultSet) {
        Machine machine = new Machine();
        try {
            machine.setId(resultSet.getInt(joinAlias + id));
            machine.setMachineCategory(categoryBuilder.machineCategoryAlias(resultSet));
            machine.setMechienCode(resultSet.getString(joinAlias + code));
            machine.setMachineNumber(resultSet.getString(joinAlias + number));
            machine.setBrand(resultSet.getString(joinAlias + brand));
            machine.setSpec(resultSet.getString(joinAlias + spec));
            machine.setStatus(resultSet.getString(joinAlias + status));
        } catch (SQLException e) {
            log.error("failed build machine", getClass());
        }

        return machine;
    }

}
