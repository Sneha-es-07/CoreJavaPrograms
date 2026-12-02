package operatorspack;

import java.util.Scanner;

public class CharType {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		char ch;
		
		System.out.println("Enter the character: ");
		ch=sc.next().charAt(0);
		
		if(Character.isLetter(ch)) {
			System.out.println("character is alphaber: "+ch);
		}else if(Character.isDigit(ch)) {
			System.out.println("character is Digit: "+ch);
		}else {
			System.out.println("character is special symbol: "+ch);
		}

	}

}
