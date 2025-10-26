package com.anoman.mechinerepair.commons;

import lombok.Getter;

@Getter
public class UserTableName {

    String tableName = "user";
    String idColumn = "id";
    String uniqueCodeColumn = "code";
    String usernameColumn = "name";
    String passwordColumn = "password";

}

/**
 * 'id', 'int', 'NO', 'PRI', NULL, 'auto_increment'
 * 'code', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'name', 'varchar(100)', 'NO', 'UNI', NULL, ''
 * 'password', 'varchar(100)', 'NO', '', NULL, ''
 */