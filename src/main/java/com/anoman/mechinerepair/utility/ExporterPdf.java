package com.anoman.mechinerepair.utility;

import com.anoman.mechinerepair.config.ExportDirectoryConfig;
import com.anoman.mechinerepair.config.FooterPdfBuilder;
import com.anoman.mechinerepair.utility.alert.AlertApp;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import javafx.event.ActionEvent;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.util.List;

public class ExporterPdf {

    public String fileNameExport;
    public String titleReport;
    public LocalDate starPeriode;
    public LocalDate endPeriode;
    public Integer columnCount;
    public float[] comparationSizeColumn;
    public String[] columnTitle;
    public List<String[]> strings;
    public Document document;
    public String footerCount;

    public ExporterPdf(String fileNameExport, String titleReport, LocalDate starPeriode, LocalDate endPeriode, Integer columnCount, float[] comparationSizeColumn, String[] columnTitle, List<String[]> strings, Document document, String footerCount) {
        this.fileNameExport = fileNameExport;
        this.titleReport = titleReport;
        this.starPeriode = starPeriode;
        this.endPeriode = endPeriode;
        this.columnCount = columnCount;
        this.comparationSizeColumn = comparationSizeColumn;
        this.columnTitle = columnTitle;
        this.strings = strings;
        this.document = document;
        this.footerCount = footerCount;
    }

    public void fncPdf() throws FileNotFoundException {

        AlertApp alertApp = new AlertApp();

        File pdfFile = ExportDirectoryConfig.getPdfFile(fileNameExport);

        Font normal = FontFactory.getFont(FontFactory.HELVETICA, 12);                  // normal
        Font bold   = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);             // tebal
        Font italic = FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 12);          // miring
        Font big    = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);

        PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(pdfFile));
        document.open();

        writer.setPageEvent(new FooterPdfBuilder());

        Paragraph title = new Paragraph(titleReport, big);
        title.setAlignment(Paragraph.ALIGN_CENTER);
        document.add(title);

        if (starPeriode != null || endPeriode != null) {
            Paragraph subTitle = new Paragraph("Periode : " + String.valueOf(starPeriode + " s/d " + endPeriode), normal);
            subTitle.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(subTitle);
        }

        Paragraph space = new Paragraph("\n\n");
        document.add(space);

        PdfPTable table = new PdfPTable(columnCount);
        table.setWidthPercentage(100);
        table.setWidths(comparationSizeColumn);


        for (String s : columnTitle) {
            PdfPCell cell = new PdfPCell(new Paragraph(s, normal));
            cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
            cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
            table.addCell(cell);
        }

        for (String[] string : strings) {
            for (int i = 0; i < columnTitle.length; i++) {
                table.addCell(string[i]);
            }
        }

        Paragraph count = new Paragraph(footerCount + " : " + strings.size());
        count.setAlignment(Paragraph.ALIGN_LEFT);

        document.add(table);
        document.add(count);
        document.close();

        alertApp.showAlert("info", "Berhasil Exporr PDF");

    }

}
