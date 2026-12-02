package looppackage;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int choice;
		char option;
		int num1;
		int num2;

		do {
			System.out.println("==========Arithmetic Opertaions==============");
			System.out.println("1.Addition(+)\n2.subtraction(-)\n3.Multiplication(*)\n4.division(/)\n5.exit");
			System.out.println("enter your choice");
			choice = sc.nextInt();
			System.out.println("enter number1 ");
			num1 = sc.nextInt();
			System.out.println("enter number2 ");
			num2 = sc.nextInt();
			

			switch (choice) {
			case 1: {
				System.out.println("Addition: " + (num1 + num2));
				break;
			}
			case 2: {
				System.out.println("subtraction: " + (num1 - num2));
				break;
			}
			case 3: {
				System.out.println("Multiplication: " + (num1 * num2));
				break;
			}
			case 4: {
				System.out.println("division: " + (num1 / num2));
				break;
			}
			case 5: {
				System.out.println("Thank you");
				System.exit(0);
			}
			default:
				System.out.println("Enter valid option");
			}
			System.out.println("do you want to continue (y/n)");
			option = sc.next().charAt(0);
			if (option == 'n' || option == 'N') {
				break;
			}

		} while (true);
		

	}

}
