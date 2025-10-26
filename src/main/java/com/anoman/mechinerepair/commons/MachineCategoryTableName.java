package com.anoman.mechinerepair.commons;

import lombok.Getter;

@Getter
public class MachineCategoryTableName {

    String tableName = "machine_category";

    String idColumn = "id";

    String codeColumn = "code_category";

    String nameColumn = "category_name";

    String description = "description";

}

/**
 * 'id', 'int', 'NO', 'PRI', NULL, 'auto_increment'
 * 'code_category', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'category_name', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'description', 'text', 'YES', '', NULL, ''
 */
