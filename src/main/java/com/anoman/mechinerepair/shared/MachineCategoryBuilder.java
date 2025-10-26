package com.anoman.mechinerepair.shared;

import com.anoman.mechinerepair.commons.MachineCategoryTableName;
import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import lombok.extern.slf4j.Slf4j;

import java.sql.ResultSet;
import java.sql.SQLException;

@Slf4j
public class MachineCategoryBuilder {

    MachineCategoryTableName tableName = new MachineCategoryTableName();

    String table = tableName.getTableName() + ".";
    String id = tableName.getIdColumn();
    String code = tableName.getCodeColumn();
    String name = tableName.getNameColumn();
    String description = tableName.getDescription();

    String joinAlias = "mc.";

    public MachineCategory machineCategory(ResultSet resultSet) {
        MachineCategory machineCategory = new MachineCategory();

        try {
            machineCategory.setId(resultSet.getInt(table + id));
            machineCategory.setCode(resultSet.getString(table + code));
            machineCategory.setName(resultSet.getString(table + name));
            machineCategory.setDescription(resultSet.getString(table + description));
        } catch (SQLException e) {
            log.error("Failed Build Machine Category");
        }

        return machineCategory;
    }

    public MachineCategory machineCategoryAlias(ResultSet resultSet) {
        MachineCategory machineCategory = new MachineCategory();

        try {
            machineCategory.setId(resultSet.getInt(joinAlias + id));
            machineCategory.setCode(resultSet.getString(joinAlias + code));
            machineCategory.setName(resultSet.getString(joinAlias + name));
            machineCategory.setDescription(resultSet.getString(joinAlias + description));
        } catch (SQLException e) {
            log.error("Failed Build Machine Category Alias");
        }

        return machineCategory;
    }

}
