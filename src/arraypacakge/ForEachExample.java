package arraypacakge;

import java.util.Scanner;

public class ForEachExample {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int size;
		int[] arr;

		System.out.println("Enter the size of an array: ");
		size = sc.nextInt();
		arr = new int[size];
		System.out.println("Enter the size of an array: ");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.print("Array Elements: ");
		for (int num : arr) {
			System.out.print(num+" ");
		}

		sc.close();
	}

}
