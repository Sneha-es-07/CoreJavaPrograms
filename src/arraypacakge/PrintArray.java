package arraypacakge;

import java.util.Scanner;

public class PrintArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int size;

		System.out.println("Enter the size: ");
		size = sc.nextInt();
		int[] arr = new int[size];
		System.out.println("Enter the numbers: ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Array: ");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

		sc.close();

	}

}
