package arraypacakge;

import java.util.Scanner;

public class PrintTwoDArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int row;
		int col;
		int[][] num;

		System.out.println("enter the no.of row: ");
		row = sc.nextInt();
		System.out.println("enter the no.of column: ");
		col = sc.nextInt();

		num = new int[row][col];

		System.out.println("Enter the elemets");

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				num[i][j] = sc.nextInt();
			}
		}

		System.out.println("Array Elements are: ");

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print(num[i][j]+"\t");
			}
			System.out.println();
		}
		sc.close();
	}

}
