package com.anoman.mechinerepair.commons;

import lombok.Getter;

@Getter
public class SparePartTableName {

    String tableName = "spare_parts";

    String id = "id";

    String unitId = "unit_id";

    String code = "code";

    String name = "part_name";

    String description = "description";
}

/**
 * 'id', 'int', 'NO', 'PRI', NULL, 'auto_increment'
 * 'unit_id', 'int', 'NO', 'MUL', NULL, ''
 * 'code', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'part_name', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'description', 'text', 'YES', '', NULL, ''
 */
