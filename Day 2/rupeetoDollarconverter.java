//6.Input currency in rupees and output in USD.
import java.util.Scanner;

public class rupeetoDollarconverter{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the rupees :");
        double rupee=sc.nextDouble();
        double dollar=(rupee/94.45);
        System.out.println(rupee+" in USD is :"+dollar);
        sc.close();
    }
}
