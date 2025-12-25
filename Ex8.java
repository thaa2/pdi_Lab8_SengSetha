package Lab8;

import java.sql.Date;

abstract class ReportService {
    String reportName ;
    Date createdDate ;
    String format ;

    ReportService (String reportName , String format){
        this.reportName = reportName ;
        this.format = format ;
        this.createdDate = new Date(2025-12-25);
    }
    abstract void generate();
    abstract void export();
    abstract void preview();
}
class PDFReport extends ReportService {
     PDFReport (String reportName){
        super(reportName, "PDF");
    }
    @Override
    void generate() {
        System.out.println("Generating PDF report: "+reportName);
        System.out.println("Created Date: "+createdDate);
    }

    @Override
    void export() {
        System.out.println("Exporting PDF report...");
    }

    @Override
    void preview() {
        System.out.println("Previewing PDF report...");
    }
}
class ExcelReport extends ReportService {

    ExcelReport (String reportName){
        super(reportName, "Excel");
    }

    @Override
    void generate() {
       System.out.println("Generating Excel report: "+reportName);
       System.out.println("Created Date: "+createdDate);
    }

    @Override
    void export() {
        System.out.println("Exporting Excel report...");
    }

    @Override
    void preview() {
       System.out.println("Previewing Excel report...");
    }
}
class ReportDeliveryService {
    void sendEmail (ReportService report){
        System.out.println("Sending: "+report.format);
        System.out.println("Report Via Email: "+report.reportName);
    }
}
public class Ex8 {
    public static void main (String[]args){
        PDFReport pdf ;
        pdf = new PDFReport("SengSetha_lab8.pdf");
        pdf.generate();
    }
    
}
