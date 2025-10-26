package com.anoman.mechinerepair.shared;

import com.anoman.mechinerepair.commons.UseOfPartTableName;
import com.anoman.mechinerepair.model.useofpart.UseOfPart;
import lombok.extern.slf4j.Slf4j;

import java.sql.ResultSet;
import java.sql.SQLException;

@Slf4j
public class UseOfPartBuilder {

    MachineRepairBuilder machineRepairBuilder = new MachineRepairBuilder();
    SparePartBuilder sparePartBuilder = new SparePartBuilder();

    UseOfPartTableName tableName = new UseOfPartTableName();
    String table = tableName.getTableName() + ".";
    String id = tableName.getIdColumn();
    String code = tableName.getCodeColumn();
    String repairId = tableName.getRepairIdColumn();
    String partId = tableName.getPartIdColumn();
    String qty = tableName.getQtyColumn();

    public UseOfPart useOfPart (ResultSet resultSet) {
        UseOfPart useOfPart = new UseOfPart();
        try {
            useOfPart.setId(resultSet.getInt(table + id));
            useOfPart.setCode(resultSet.getString(table + code));
            useOfPart.setMachineRepair(machineRepairBuilder.machineRepair(resultSet));
            useOfPart.setSparePart(sparePartBuilder.sparePart(resultSet));
            useOfPart.setQty(resultSet.getDouble(table + qty));
        } catch (SQLException e) {
            log.error("failed build useofpart :" + String.valueOf(e), getClass());
        }

        return useOfPart;
    }

}
