package decisionpack;

import java.util.Scanner;

public class Palidrome {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		int num;
		
		System.out.println("Enter the number: ");
		num=sc.nextInt();
		int target=num;
		
		int rev=0;
		while(num!=0) {
			int rem=num%10;
			rev=rev*10+rem;
			num=num/10;
		}
		
		if(rev==target) {
			System.out.println(target +" is palimdrome");
		}else {
			System.out.println(target +" is not palimdrome");
		}
		
		sc.close();

	}

}
