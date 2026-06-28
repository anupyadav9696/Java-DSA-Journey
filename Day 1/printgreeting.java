
import java.util.Scanner;

//2.Take name as input and print a greeting message for that particular name.

public class printgreeting {
   @SuppressWarnings("ConvertToTryWithResources")
   public static void main(String[] args) {
       Scanner input=new Scanner(System.in);
       String name=input.next();
       System.out.println("Hello !"+name);
       input.close();
   }
}
