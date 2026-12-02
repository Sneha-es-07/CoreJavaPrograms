package operatorspack;
import java.util.*;

public class LargerOfTwoNum {

	public static void main(String[] args) {
		int numOne;
		int numTwo;
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter numOne:");
		numOne=sc.nextInt();
		
		System.out.println("Enter numtwo:");
		numTwo=sc.nextInt();
		
		int result=(numOne>numTwo)?numOne:numTwo;
		System.out.println("The larget number = "+result);
	}

}
