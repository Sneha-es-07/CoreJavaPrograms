package decisionpack;

import java.util.Scanner;

public class NestedIfExample {

	public static void main(String[] args) {
		int age;
		char gender;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your age: ");
		age=sc.nextInt();
		
		if(age>=18) {
			System.out.println("Enter you gender: ");
			gender=sc.next().charAt(0);
			
			if(gender=='F'||gender=='f') {
				System.out.println("coviShield");
			}else if(gender=='M'|| gender=='m') {
				System.out.println("covaccine");
			}
		}else {
			System.out.println("no vaccine");
		}
		sc.close();
	}

}
