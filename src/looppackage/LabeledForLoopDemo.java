package looppackage;

public class LabeledForLoopDemo {

	public static void main(String[] args) {
		outerLoop: for (int i = 1; i <= 3; i++) {
			System.out.println("outerLoop iteration: " + i);

			innerLoop: for (int j = 1; j <= 3; j++) {
				System.out.println("inner loop iteration: " + j);

				if (j == 2) {
					System.out.println("Breaking the inner loop");
					break innerLoop;
				}
			}
			if (i == 2) {
				System.out.println("Breaking the inner loop");
				break outerLoop;
			}

		}

	}

}
