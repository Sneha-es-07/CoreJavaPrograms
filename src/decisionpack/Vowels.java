package decisionpack;

import java.util.Scanner;

public class Vowels {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		char letter;

		System.out.println("Enter the Alphabet: ");
		letter=sc.next().charAt(0);
		letter=Character.toLowerCase(letter);
		
		switch (letter) {
		case 'a','e','i','o','u': {
			System.out.println(letter +" is vowel");
			break;
		}
		default:
			System.out.println(letter +" is consonent");
		}
		sc.close();
	}

}
