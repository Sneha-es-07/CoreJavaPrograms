package arraypacakge;

import java.util.Scanner;

public class GreatestNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int size;
		int[] arr;
		
		System.out.println("Enter the size od an array: ");
		size = sc.nextInt();
		arr = new int[size];
		System.out.println("Enter the Array elements: ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		int greatest = arr[0];

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > greatest) {
				greatest = arr[i];
			}
		}
		
		System.out.println("Greatest Number is "+greatest);
		
		sc.close();

	}

}
