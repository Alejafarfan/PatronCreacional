/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patronCreacional;

/**
 *
 * @author farfa
 */
public class ExcelReportCreator extends ReportCreator {
    private int numberSheets;
    private String dataRange;
    private String cellFormat;
    private String contentStats;

    public ExcelReportCreator(int numberSheets, String dataRange, String cellFormat, String contentStats) {
        this.numberSheets = numberSheets;
        this.dataRange = dataRange;
        this.cellFormat = cellFormat;
        this.contentStats = contentStats;
    }

    @Override
    public Report createReport() {
        return new ExcelReport(numberSheets, dataRange, cellFormat, contentStats);
    }
}

