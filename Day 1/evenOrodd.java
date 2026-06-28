
import java.util.Scanner;

// 1.Write a program to print whether a number is even or odd, also take input from the user.
public class evenOrodd{
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        if(num%2==0){
            System.out.println(num+" : is a even number");
        }
        else{
            System.out.println(num+" : is a odd number");
        }
        input.close();
    }
}