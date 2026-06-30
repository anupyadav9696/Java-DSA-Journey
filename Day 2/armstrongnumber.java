//9.To find Armstrong Number between two given number.

import java.util.Scanner;

public class armstrongnumber {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the starting number");
		int m = sc.nextInt();
		System.out.println("Enter the ending number");
		int n = sc.nextInt();

		for (int i = m; i <= n; i++) {
			int count = 0;
			int sum = 0;
			int temp = i;
			while (temp > 0) {
				temp = temp / 10;
				count++;
			}
			temp = i;
			while (temp > 0) {
				sum = sum + (int) Math.pow(temp % 10, count);
				temp = temp / 10;
			}
			if (sum == i) {
				System.out.println("Armstrong Number :" + sum);
			}
		}
		sc.close();

	}
}
