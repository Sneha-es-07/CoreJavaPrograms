package arraypacakge;

import java.util.Scanner;

public class ForEachPrintStringArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int size;
		String[] arr;

		System.out.println("Enter the size of an array: ");
		size = sc.nextInt();
		arr = new String[size];
		System.out.println("Enter the Elements of an array: ");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.next();
		}
		System.out.print("Array Elements: ");
		for (String name : arr) {
			System.out.print(name + " ");
		}

		sc.close();

	}

}
