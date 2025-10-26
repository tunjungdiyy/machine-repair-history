package com.anoman.mechinerepair.shared;

import com.anoman.mechinerepair.commons.SparePartTableName;
import com.anoman.mechinerepair.model.sparepart.SparePart;
import lombok.extern.slf4j.Slf4j;

import java.sql.ResultSet;
import java.sql.SQLException;

@Slf4j
public class SparePartBuilder {

    UnitsBuilder unitsBuilder = new UnitsBuilder();

    SparePartTableName tableName = new SparePartTableName();
    String table  = tableName.getTableName() + ".";
    String id = tableName.getId();
    String unitId = tableName.getUnitId();
    String code = tableName.getCode();
    String name = tableName.getName();
    String desc = tableName.getDescription();

    public SparePart sparePart(ResultSet resultSet) {
        SparePart sparePart = new SparePart();

        try {
            sparePart.setId(resultSet.getInt(table + id));
            sparePart.setUnit(unitsBuilder.unit(resultSet));
            sparePart.setPartCode(resultSet.getString(table + code));
            sparePart.setPartName(resultSet.getString(table + name));
            sparePart.setDescription(resultSet.getString(table + desc));
        } catch (SQLException e) {
            log.error("failed build SparePart", getClass());
        }

        return sparePart;
    }


}
