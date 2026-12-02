package operatorspack;

public class ArithmeticOperators {

	public static void main(String[] args) {
		// Arithmetic operators are +,-,*,/,,%

		int a = 20;
		int b = 10;
		System.out.println("Sum= " + (a + b));
		System.out.println("Subtraction= " + (a - b));
		System.out.println("multiplication= " + (a * b));
		System.out.println("division= " + (a / b));
		System.out.println("modulo= " + (a % b));
		// a++ = post increment operator
		a++;
		System.out.println("a after increment= " + a);
		//b-- = post decrement operator
		b--;
		System.out.println("b after decrement= " + b);

	}

}
