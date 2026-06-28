//5.Take 2 numbers as input and print the largest number.
import java.util.Scanner;

public class largestnumber {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the  first number :");
        int num1=sc.nextInt();
        System.out.print("Enter the second number :");
        int num2=sc.nextInt();
        if(num1==num2){
            System.out.println("Both the numbers are same");
        }
        else if(num1>num2){
            System.out.println(num1+" : is the greatest number");
        }
        else{
            System.out.println(num2+" : is the greatest number");
        }
        sc.close();
    }

}
