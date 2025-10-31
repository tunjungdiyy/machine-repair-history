package com.anoman.mechinerepair.utility;

import com.anoman.mechinerepair.config.ExportDirectoryConfig;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import javafx.event.ActionEvent;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ExporterExcel {

    public String sheetName;
    public String[] titleColumn;
    public List<String[]> stringList;
    public String fileName;
    public String footerCount;
    public String tittleReport;
    public LocalDate from;
    public LocalDate to;

    public ExporterExcel(String sheetName, String[] titleColumn, List<String[]> stringList, String fileName, String footerCount, String tittleReport, LocalDate from, LocalDate to) {
        this.sheetName = sheetName;
        this.titleColumn = titleColumn;
        this.stringList = stringList;
        this.fileName = fileName;
        this.footerCount = footerCount;
        this.tittleReport = tittleReport;
        this.from = from;
        this.to = to;
    }

    public void fncExcel() throws IOException {

        AlertApp alertApp = new AlertApp();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet(sheetName);

        setTitle(sheet, workbook);
        // ======= Style Header =======
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 12);
        headerStyle.setFont(headerFont);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);

        Row header = sheet.createRow(3);
        for (int i = 0; i < titleColumn.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(titleColumn[i]);
            cell.setCellStyle(headerStyle);
        }

        int rowIndext = 4;

        for (String[] strings : stringList) {
            Row row = sheet.createRow(rowIndext++);
            for (int i = 0; i < strings.length; i++) {
                row.createCell(i).setCellValue(strings[i]);
            }
        }

        // ======= Auto-size kolom =======
        for (int i = 0; i < titleColumn.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // set count data table
        countDataTable(sheet, stringList, workbook);

        // date export
        setFooterdateExport(sheet, workbook);

        // ======= Tentukan direktori tujuan =======
        File fileexcel = ExportDirectoryConfig.getXlxs(fileName);

        try (FileOutputStream fos = new FileOutputStream(fileexcel)) {
            workbook.write(fos);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        workbook.close();

        alertApp.showAlert("info", "berhasil expor excel");
    }

    void setFooterdateExport(Sheet sheet, Workbook workbook) {
        // ambil baris setelah data terakhir
        int lastRow = sheet.getLastRowNum() + 2; // kasih jarak 1 baris
        Row footerRow = sheet.createRow(lastRow);

        Cell footerCell = footerRow.createCell(0);
        String waktuExport = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        footerCell.setCellValue("Di Export: " + waktuExport);

        // merge biar jadi 1 cell panjang
        sheet.addMergedRegion(new CellRangeAddress(
                lastRow, lastRow, 0, 2
        ));

        // style biar mirip catatan kaki
        CellStyle footerStyle = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.Font footerFont = workbook.createFont();
        footerFont.setItalic(true);
        footerFont.setFontHeightInPoints((short) 10);
        footerStyle.setFont(footerFont);
        footerCell.setCellStyle(footerStyle);
    }


    void countDataTable(Sheet sheet, List<String[]> list, Workbook workbook) {
        // ambil baris setelah data terakhir
        int lastRow = sheet.getLastRowNum() + 2; // +2 biar ada jarak

        Row footerRow = sheet.createRow(lastRow);
        Cell footerCell = footerRow.createCell(0);
        footerCell.setCellValue(footerCount + " : " + list.size());

        // Style footer
        CellStyle footerStyle = workbook.createCellStyle();
        Font footerFont = workbook.createFont();
        footerFont.setBold(true);
        footerFont.setFontHeightInPoints((short) 12);
        footerStyle.setFont(footerFont);
        footerStyle.setAlignment(HorizontalAlignment.RIGHT);

        // merge cell biar rata kanan ke 3 kolom
        sheet.addMergedRegion(new CellRangeAddress(
                lastRow, lastRow, 0, 2
        ));
        footerCell.setCellStyle(footerStyle);
    }

    void setTitle(Sheet sheet, Workbook workbook) {
        // ======= Judul di atas tabel =======
        Row titleRow = sheet.createRow(0);
        Cell titleCell = titleRow.createCell(0);
        titleCell.setCellValue(tittleReport);

        // Style judul
        CellStyle titleStyle = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.Font titleFont = workbook.createFont();
        titleFont.setBold(true);
        titleFont.setFontHeightInPoints((short) 16); // lebih besar
        titleStyle.setFont(titleFont);
        titleStyle.setAlignment(HorizontalAlignment.CENTER);
        titleCell.setCellStyle(titleStyle);

        if (from != null && to != null) {
            Row subTitleRow = sheet.createRow(1);
            Cell subTitleCell = subTitleRow.createCell(0);
            subTitleCell.setCellValue("Periode : " + from.toString() + " s/d " + to.toString());

            CellStyle subtitleStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font subtitleFont = workbook.createFont();
            subtitleFont.setBold(false);
            subtitleFont.setFontHeightInPoints((short) 11);
            subtitleStyle.setFont(subtitleFont);
            subtitleStyle.setAlignment(HorizontalAlignment.CENTER);
            subTitleCell.setCellStyle(subtitleStyle);

        }



        // merge cell judul biar rata tengah di atas semua kolom
        sheet.addMergedRegion(new CellRangeAddress(
                0, // baris awal
                0, // baris akhir
                0, // kolom awal
                titleColumn.length - 1  // kolom akhir (sesuaikan jumlah kolom)
        ));

        // Tambahkan sedikit jarak: header mulai di baris ke-2
        Row header = sheet.createRow(2);
    }
}
