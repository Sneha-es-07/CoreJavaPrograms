package arraypacakge;

public class TwoDPrintUsingForeach {

	public static void main(String[] args) {
		
		int[][] twoADArr= {
				{1,2,3},
				{4,5,6},
				{7,8,9}
		};
		
		for(int[] rowValue:twoADArr) {
			for(int colValue:rowValue) {
				System.out.print(colValue+" ");
			}
			System.out.println();
		}

	}

}
