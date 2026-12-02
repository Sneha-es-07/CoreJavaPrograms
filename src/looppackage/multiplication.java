package looppackage;

import java.util.Scanner;

public class multiplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int start;
		int end;
		int no;
		int product;

		System.out.println("Enter start :");
		start = sc.nextInt();

		System.out.println("Enter end :");
		end = sc.nextInt();

		System.out.println("Enter no :");
		no = sc.nextInt();

		while (start <= end) {
			product = start * no;
			System.out.println(start + "*" + no + "=" + product);
			start++;
		}
		sc.close();

	}

}
