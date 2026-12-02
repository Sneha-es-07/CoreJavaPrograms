package looppackage;

import java.util.Scanner;

public class AtmDemoInfiniteDoWhile {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choice;
		int balance=10000;
		
		do {
			System.out.println("========ATM MENU========");
			System.out.println("1. Check Balance");
			System.out.println("2. Withdraw");
			System.out.println("3. Exit");
			System.out.println("Enter your choice: ");
			choice=sc.nextInt();
			
			switch (choice) {
			case 1: {
				System.out.println("Balace Amount: "+balance);	
				break;
			}
			case 2: {
				System.out.println(" Enter withdraw amount: ");
				int amount=sc.nextInt();
				balance-=amount;
				System.out.println("Remaining Balance ="+balance);
				break;
			}
			case 3: {
				System.out.println("Thank you!!!!!!!1");	
				System.exit(0);
			}
			default:
				System.out.println("Invalid Choice....\nplease enter valid options");
			}
	
		}while(true);
		
	}

}
