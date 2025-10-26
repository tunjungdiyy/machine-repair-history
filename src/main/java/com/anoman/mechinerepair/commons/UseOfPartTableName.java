package com.anoman.mechinerepair.commons;

import lombok.Getter;

@Getter
public class UseOfPartTableName {

    String tableName = "repair_use_part";

    String idColumn = "id";

    String codeColumn = "code";

    String repairIdColumn = "repair_id";

    String partIdColumn = "part_id";

    String qtyColumn = "qty";

}

/**
 * 'id', 'int', 'NO', 'PRI', NULL, 'auto_increment'
 * 'code', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'repair_id', 'int', 'NO', 'MUL', NULL, ''
 * 'part_id', 'int', 'NO', 'MUL', NULL, ''
 * 'qty', 'int', 'YES', '', '0', ''
 */
