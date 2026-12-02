package arraypacakge;

public class AddTwoMatrix {

	public static void main(String[] args) {

		int arrOne[][] = { { 1, 2 }, { 3, 4 } };
		int arrTwo[][] = { { 5, 6 }, { 7, 8 } };
		int sum[][] = new int[2][2];
		System.out.println("Result array: ");
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 2; j++) {
				sum[i][j] = arrOne[i][j] + arrTwo[i][j];
				System.out.print(sum[i][j] + "\t");
			}
			System.out.println();
		}

	}

}
