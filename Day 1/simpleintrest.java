
import java.util.Scanner;

//3.Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.

public class simpleintrest{
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the Pricipal amount First:");
        float principal=input.nextFloat();
        System.out.print("Enter the Rate of intrest:");
        float rate=input.nextFloat();
        System.out.print("Enter the time :");
        float time=input.nextFloat();
        double SI=(principal*rate*time)/100;
        System.out.println(SI+": is the Simple Intrest");
        input.close();
    }
}