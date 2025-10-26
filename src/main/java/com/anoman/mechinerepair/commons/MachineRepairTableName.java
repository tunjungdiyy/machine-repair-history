package com.anoman.mechinerepair.commons;

import lombok.Getter;

@Getter
public class MachineRepairTableName {

    String tableName = "machine_repair";
    String idColumn = "id";
    String machineIdColumn = "machine_id";
    String codeRepair = "code_repair";
    String starDateColumn = "start_date";
    String endDateColumn = "end_date";
    String teamColumn = "team";
    String descColumn = "description";

}

/**
 * 'id', 'int', 'NO', 'PRI', NULL, 'auto_increment'
 * 'machine_id', 'int', 'NO', 'MUL', NULL, ''
 * 'code_repair', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'start_date', 'mediumtext', 'NO', '', NULL, ''
 * 'end_date', 'mediumtext', 'NO', '', NULL, ''
 * 'team', 'varchar(100)', 'YES', '', '', ''
 * 'description', 'text', 'YES', '', NULL, ''
 */
