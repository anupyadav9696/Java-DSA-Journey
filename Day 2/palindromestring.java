//8. To find out whether the given String is Palindrome or not.
import java.util.Scanner;

public class palindromestring {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name :");
        String name=sc.next();
        String rev="";
        for(int i=name.length()-1;i>=0;i--){
            rev=rev+name.charAt(i);
        }
        if(name.equals(rev)){
            System.out.println("Palindrome String");
        }else{
            System.out.println("Not a Palindrome String");
        }
        sc.close();
    }
}
