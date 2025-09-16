/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patronCreacional;

/**
 *
 * @author farfa
 */
public class PdfReport implements Report{
   private double margin;
    private String font;
    private String pageSize;

    public PdfReport(double margin, String font, String pageSize) {
        this.margin = margin;
        this.font = font;
        this.pageSize = pageSize;
}
    @Override
    public void reportGenerate() {
        System.out.println("Su PDF se esta generando...");
        System.out.printf("Configuración PDF = margin: %.1f, font: %s, pageSize: %s%n", margin, font, pageSize);
    }

    @Override
    public void reportExport() {
       System.out.println("Exportando PDF a un archivo 'Report.pdf'");
    }
    
}
