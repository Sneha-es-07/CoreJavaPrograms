package looppackage;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {

		int number;
		int rev = 0;
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number: ");
		number = sc.nextInt();

		while (number != 0) {
			int digit = number % 10;
			rev = rev * 10 + digit;
			number = number / 10;
		}
		System.out.println("Reverse =>" + rev);
		sc.close();
	}

}
