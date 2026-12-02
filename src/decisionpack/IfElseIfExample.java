package decisionpack;

import java.util.Scanner;

public class IfElseIfExample {

	public static void main(String[] args) {
		int age;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your age: ");
		age = sc.nextInt();
		if (age >= 60) {
			System.out.println("you are eligble to take covishield");
		} else if (age >= 40 && age < 60) {
			System.out.println("you are eligble to take covaccine");
		} else if (age >= 18 && age < 40) {
			System.out.println("you are eligble to take pfizer");
		} else if (age >= 12 && age < 18) {
			System.out.println("you are eligble to take sputnik V");
		} else {
			System.out.println("Not allowed to take covid vaccine");
		}
		sc.close();
	}

}
