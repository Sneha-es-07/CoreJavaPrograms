package arraypacakge;

public class PrintStringUsingForeach {

	public static void main(String[] args) {

		String[][] names= {
				{"a","b","c","d"},
				{"apple","orange","kiwi","grapes"}
		};
		
		for(String[] oneD:names) {
			for(String val:oneD) {
				System.out.print(val+" ");
			}
			System.out.println();
		}

	}

}
