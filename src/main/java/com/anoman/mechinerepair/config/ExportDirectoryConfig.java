package com.anoman.mechinerepair.config;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExportDirectoryConfig {

    private static final String DIRECTORY_NAME = "mechine-repair";


    public static File getExportDirectory() {
        String userHome = System.getProperty("user.home");
        File dir = new File(userHome, DIRECTORY_NAME);

        if (!dir.exists()) {
            dir.mkdirs(); // buat folder kalau belum ada
        }

        return dir;
    }


    private static String addTimestamp(String filename) {
        String baseName = filename.replace(".pdf", "");
        String timestamp = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
        return baseName + "-" + timestamp + ".pdf";
    }

    private static String addTimestampXlxs(String filename) {
        String baseName = filename.replace(".xlsx", "");
        String timestamp = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
        return baseName + "-" + timestamp + ".xlsx";
    }

    public static File getPdfFile(String filename) {
        return new File(getExportDirectory(), addTimestamp(filename));
    }

    public static File getXlxs(String filename) {
        return new File(getExportDirectory(), addTimestampXlxs(filename));
    }

}
