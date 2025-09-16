/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patronCreacional;

/**
 *
 * @author farfa
 */
public abstract class ReportCreator {
    public abstract Report createReport();

    public void generateAndExport() {
        Report r = createReport();
        r.reportGenerate();
        r.reportExport();
    }
}

