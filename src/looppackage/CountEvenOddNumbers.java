package looppackage;

public class CountEvenOddNumbers {

	public static void main(String[] args) {

		int countEven = 0;
		int countOdd = 0;

		for (int i = 1; i <= 25; i++) {
			if (i % 2 == 0) {
				countEven++;
			} else {
				countOdd++;
			}
		}
		System.out.println("No.of Even Numbers= " + countEven);
		System.out.println("No.of odd Numbers= " + countOdd);

	}

}
