/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patronCreacional;

/**
 *
 * @author farfa
 */
public class HtmlReport implements Report {
    private String cssStyles;
    private String domStructure;

    public HtmlReport(String cssStyles, String domStructure) {
        this.cssStyles = cssStyles;
        this.domStructure = domStructure;
    }

    @Override
    public void reportGenerate() {
        System.out.println("Generando HTML...");
        System.out.println("CSS usado: " + cssStyles);
        System.out.println("Estructura DOM: " + domStructure);
    }

    @Override
    public void reportExport() {
        System.out.println("Exportando HTML a archivo 'report.html'");
    }
}

