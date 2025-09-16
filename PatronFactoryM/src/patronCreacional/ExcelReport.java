/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patronCreacional;

/**
 *
 * @author farfa
 */
public class ExcelReport implements Report {
    private int numberSheets;
    private String dataRange;
    private String cellFormat;
    private String contentStats;

    public ExcelReport(int numberSheets, String dataRange, String cellFormat, String contentStats) {
        this.numberSheets = numberSheets;
        this.dataRange = dataRange;
        this.cellFormat = cellFormat;
        this.contentStats = contentStats;
    }

    @Override
    public void reportGenerate() {
        System.out.println("Su Excel se esta Generando...");
        System.out.printf("Hojas: %d, rango: %s, formato celdas: %s, stats: %s%n", numberSheets, dataRange, cellFormat, contentStats);
    }

    @Override
    public void reportExport() {
        System.out.println("Exportando Excel a un archivo 'report.xlsx'");
    }
}

