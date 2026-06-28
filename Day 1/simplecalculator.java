//4:Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)
import java.util.Scanner;

public class simplecalculator {
    @SuppressWarnings({"ConvertToStringSwitch", "ConvertToTryWithResources"})
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number ");
        int num1=input.nextInt();
        System.out.println("Enter the second number");
        int num2=input.nextInt();
        System.out.println("Enter the operator (+,-,*,/");
        String operator=input.next();
        if(operator.equals("+")){
            int sum=num1+num2;
            System.out.println(sum+" is the sum of two numbers");
        }
        else if(operator.equals("-")){
             int sub=num1-num2;
            System.out.println(sub+" is the sum of two numbers");
        }else if(operator.equals("*")){
             int mul=num1*num2;
            System.out.println(mul+" is the sum of two numbers");
        }
        else if(operator.equals("/")){
             int div=num1-num2;
            System.out.println(div+" is the sum of two numbers");
        }
        input.close();
    }
}
