/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patronCreacional;

/**
 *
 * @author farfa
 */
public class HtmlReportCreator extends ReportCreator {
    private String cssStyles;
    private String domStructure;

    public HtmlReportCreator(String cssStyles, String domStructure) {
        this.cssStyles = cssStyles;
        this.domStructure = domStructure;
    }

    @Override
    public Report createReport() {
        return new HtmlReport(cssStyles, domStructure);
    }
}

