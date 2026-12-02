package arraypacakge;

public class ArrayExampleTwo {

	public static void main(String[] args) {

		int[] array = { 3, 67, 90, 7, 12, 4, 6, 44, 77, 8, 10 };
		int small = array[0];
		int secSmall = array[1];

		for(int i=1;i<array.length;i++) {
			if(array[i]<small) {
			secSmall=small;
			small=array[i];
			}
			else if(array[i]<secSmall && array[i]!=small) {
			secSmall=array[i];
			}
			}
			System.out.println("Second smallest : "+secSmall);
			

	}

}
