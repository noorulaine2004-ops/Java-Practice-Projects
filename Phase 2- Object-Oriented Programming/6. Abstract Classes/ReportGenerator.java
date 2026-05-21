import java.util.List;
public abstract class ReportGenerator{
    public final void generate(){
        List<String> data = fetchData();
        String formatted = formatData(data);
        printReport(formatted);
    }
    protected abstract List<String> fetchData();
    protected abstract String formatData(List<String> data){};
    public void printReport(String formatted){
        System.out.println("     REPORT CARD     ");
        System.out.println(formatted);        
    }
    public static void main(String[] args){
        ReportGenerator studentReport = new StudentReport();
        studentReport.generate();
        ReportGenerator salesReport = new SalesReport();
        salesReport.generate();
    }
}
class StudentReport extends ReportGenerator{
    @Override
    protected List<String> fetchData(){
        return List.of("Maths: 90", "Science: 85", "English: 92");
    }
    @Override
    protected String formatData(List<String> data){
        StringBuilder sb=new StringBuilder();
        for(String s:data){
            sb.append(s).append("\n");
        }
        return sb.toString();
     }
     @Override
     public void printReport(String formatted){
         System.out.println("     STUDENT REPORT CARD     ");
         System.out.println(formatted);        
     }
}
class SalesReport extends ReportGenerator{
    @Override
    protected List<String> fetchData(){
        return List.of("Fruits: 90", "Vegetables: 85", "Beverages: 92");
    }
    @Override
    protected String formatData(List<String> data){
        StringBuilder sb=new StringBuilder();
        for(String s:data){
            sb.append(s).append("\n");
        }
        return sb.toString();
     }
     @Override
     public void printReport(String formatted){
         System.out.println("     SALES REPORT CARD     ");
         System.out.println(formatted);        
     }
}