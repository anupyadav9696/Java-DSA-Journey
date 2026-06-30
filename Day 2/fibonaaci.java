//3.To calculate Fibonacci Series up to n numbers.

import java.util.Scanner;

public class fibonaaci {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = 0;
		int b = 1;
		int count = 0;
		System.out.println("Enter the number:");
		int n = sc.nextInt();
		while (count < n) {
			int fib = a + b;
			a = b;
			b = fib;
			System.out.println(fib);
			count++;
		}
		sc.close();
	}
}
