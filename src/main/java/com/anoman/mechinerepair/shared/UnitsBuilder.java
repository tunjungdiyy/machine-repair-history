package com.anoman.mechinerepair.shared;

import com.anoman.mechinerepair.commons.UnitTableName;
import com.anoman.mechinerepair.model.unit.Unit;
import lombok.extern.slf4j.Slf4j;

import java.sql.ResultSet;
import java.sql.SQLException;

@Slf4j
public class UnitsBuilder {

    UnitTableName unitTableName = new UnitTableName();

    String table = unitTableName.getTableName() + ".";
    String id = unitTableName.getIdColumn();
    String code = unitTableName.getCode();
    String name = unitTableName.getUnitName();
    String desc = unitTableName.getDesc();

    public Unit unit (ResultSet resultSet) {
        Unit unit = new Unit();

        try {
            unit.setId(resultSet.getInt(table + id));
            unit.setCode(resultSet.getString(table + code));
            unit.setUnitName(resultSet.getString(table + name));
            unit.setDescription(resultSet.getString(table + desc));
        } catch (SQLException e) {
            log.error("Failed Build Unit", getClass());
        }

        return  unit;
    }

}
