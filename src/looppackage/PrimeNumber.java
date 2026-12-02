package looppackage;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int number;

		System.out.println("Enter the number: ");
		number = sc.nextInt();

		if (number <= 0) {
			System.out.println("number is not prime number");
		}
		boolean isPrime = false;
		for (int i = 2; i < number; i++) {
			if (number % i == 0) {
				isPrime = true;
				break;
			}
		}
		if (isPrime == true) {
			System.out.println(number + " is not Prime");
		} else {
			System.out.println(number + " is Prime");
		}
		sc.close();

	}

}
