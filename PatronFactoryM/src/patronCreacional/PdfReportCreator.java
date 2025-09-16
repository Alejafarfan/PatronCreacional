/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patronCreacional;

/**
 *
 * @author farfa
 */
public class PdfReportCreator extends ReportCreator {
    private double margin;
    private String font;
    private String pageSize;

    public PdfReportCreator(double margin, String font, String pageSize) {
        this.margin = margin;
        this.font = font;
        this.pageSize = pageSize;
    }

    @Override
    public Report createReport() {
        return new PdfReport(margin, font, pageSize);
    }
}
