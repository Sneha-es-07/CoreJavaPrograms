package decisionpack;

import java.util.Scanner;

public class Todo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		char op;
		int num1;
		int num2;

		System.out.println("Enter the operator: ");
		op=sc.next().charAt(0);
		System.out.println("Enter number1: ");
		num1 = sc.nextInt();
		System.out.println("Enter the number2: ");
		num2 = sc.nextInt();

		switch (op) {
		case '+': {
			System.out.println("Addition: "+(num1+num2));
			break;
		}
		case '-': {
			System.out.println("subtraction: "+(num1-num2));
			break;
		}
		case '*': {
			System.out.println("multiplication: "+(num1*num2));
			break;
		}
		case '/': {
			System.out.println("division: "+(num1/num2));
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + op);
		}
		sc.close();
	}

}
