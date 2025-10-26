package com.anoman.mechinerepair.commons;

import lombok.Getter;

@Getter
public class UnitTableName {

    String tableName = "units";

    String idColumn = "id";

    String code = "code";

    String unitName = "unit_name";

    String desc = "description";

}

/**
 * 'id', 'int', 'NO', 'PRI', NULL, 'auto_increment'
 * 'code', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'unit_name', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'description', 'text', 'YES', '', NULL, ''
 */
