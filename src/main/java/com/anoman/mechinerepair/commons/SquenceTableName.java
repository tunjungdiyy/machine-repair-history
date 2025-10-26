package com.anoman.mechinerepair.commons;

import lombok.Getter;

@Getter
public class SquenceTableName {

    String tableName = "squence";
    String idColumn = "id";
    String entityColumn = "entity";
    String preficColumn = "prefix";
    String lastNumberColumn = "last_number";
    String periodeColumn = "periode";
    String descriptionColumn = "description";
}

/**
 * 'id', 'int', 'NO', 'PRI', NULL, 'auto_increment'
 * 'entity', 'varchar(100)', 'NO', '', NULL, ''
 * 'prefix', 'varchar(100)', 'NO', '', NULL, ''
 * 'last_number', 'bigint', 'NO', '', NULL, ''
 * 'periode', 'bigint', 'NO', '', NULL, ''
 * 'description', 'text', 'YES', '', NULL, ''
 */
