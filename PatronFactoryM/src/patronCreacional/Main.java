/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patronCreacional;

/**
 *
 * @author farfa
 */
import java.util.Scanner;

public class Main {
    // Clase cliente 
    public static void main(String[] args) {
        Scanner teclado= new Scanner(System.in);
        boolean Option = true;

        while (Option) {
            System.out.println("\n--- Menu de reportes ---");
            System.out.println("1. Generar un Reporte PDF");
            System.out.println("2. Generar un Reporte  HTML");
            System.out.println("3. Generar un Reporte Excel");
            System.out.println("4. Salir de la aplicacion ");
            System.out.print("Seleccione una opcion: ");
            String o = teclado.nextLine();

            switch (o) {
                case "1":
                    ReportCreator pdfCreator = new PdfReportCreator(2.5, "Arial", "A4");
                    pdfCreator.generateAndExport();
                    break;
                case "2":
                    ReportCreator htmlCreator = new HtmlReportCreator("body{font-family:Arial}", "<div><h1>Reporte</h1></div>");
                    htmlCreator.generateAndExport();
                    break;
                case "3":
                    ReportCreator excelCreator = new ExcelReportCreator(7, "A2:C56", "General", "Sum,Div");
                    excelCreator.generateAndExport();
                    break;
                case "4":
                    Option = false;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Error de Opcion. Intentalo de nuevo.");
            }
        }

        teclado.close();
    }
}

