import java.util.Scanner;
public class SimpleReceiptPrinter{
    public static void main(String[] args) {
        var sc=new Scanner(System.in);
        String item[]=new String[3];
        double price[]=new double[3];
        System.out.println("Enter the 3 items you are buying ");
        for(int i=0;i<3;i++){
        System.out.println("Item "+(i+1)+": ");
        item[i]=sc.nextLine();
        System.out.println("Enter the price of "+item[i]+": ");
        price[i]=sc.nextDouble();
        sc.nextLine();
        }
        System.out.println();
        System.out.println("  Receipt  ");
        System.out.println("----------------------------");
        double subtotal=0;
        System.out.printf("%-14s %10s%n", "ITEM", "PRICE");
        for(int i=0;i<3;i++){
            System.out.printf("%-17s: $%.2f%n", item[i], price[i]);
            subtotal+=price[i];
        }System.out.println("----------------------------");
        System.out.printf("%-17s: $%.2f%n", "Subtotal", subtotal);
        System.out.printf("%-17s: $%.2f%n", "Tax", subtotal*0.18);
        System.out.printf("%-17s: $%.2f%n", "Total",subtotal+subtotal*0.18);
    }
}