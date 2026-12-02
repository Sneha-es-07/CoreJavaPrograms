package operatorspack;

import java.util.Scanner;

public class LargerOfThreeNum {

	public static void main(String[] args) {
		int numOne;
		int numTwo;
		int numThree;
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter numOne:");
		numOne=sc.nextInt();
		
		System.out.println("Enter numtwo:");
		numTwo=sc.nextInt();
		
		System.out.println("Enter numThree:");
		numThree=sc.nextInt();
		
//		int result=((numOne>numTwo)?(numOne>numThree)?numOne:numTwo:numThree);
		
		int result = (numOne>numTwo&&numOne>numThree)?numOne:(numTwo>numThree)?numTwo:numThree;
		
		
		System.out.println("The larget number = "+result);

	}

}
