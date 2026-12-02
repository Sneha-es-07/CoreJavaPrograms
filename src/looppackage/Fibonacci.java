package looppackage;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int first = 0;
		int sec = 1;
		int third;
		int num;

		System.out.println("Enter the number: ");
		num = sc.nextInt();
		System.out.print("Fibonocci Series: " + first + "," + sec);
		for (int i = 2; i <= num; i++) {
			third = first + sec;
			System.out.print("," + third);
			first = sec;
			sec = third;
		}
		sc.close();

	}

}
