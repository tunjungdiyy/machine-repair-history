package com.anoman.mechinerepair.commons;

import lombok.Getter;

@Getter
public class MachineTableName {

    String tableName = "machine";

    String idColumn = "id";

    String categoryIdColumn = "category_id";

    String machineCodeColumn = "machine_code";

    String machineNumberColumn = "machine_number";

    String brandColumn = "brand";

    String specColumn = "spec";

    String statusColumn = "status";

}

/**
 * 'id', 'int', 'NO', 'PRI', NULL, 'auto_increment'
 * 'category_id', 'int', 'NO', 'MUL', NULL, ''
 * 'machine_code', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'machine_number', 'varchar(20)', 'NO', '', NULL, ''
 * 'brand', 'varchar(100)', 'YES', '', '', ''
 * 'spec', 'varchar(100)', 'YES', '', '', ''
 * 'status', 'enum(\'ACTIVE\',\'NOT-ACTIVE\')', 'NO', '', NULL, ''
 */
