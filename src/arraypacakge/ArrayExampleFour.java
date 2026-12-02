package arraypacakge;

public class ArrayExampleFour {

	public static void main(String[] args) {
		
		int[] array= {3,67,90,7,12,4,6,44,77,8,10};
		int sum=0;
		
		for(int num:array) {
			sum=sum+num;
		}
		System.out.println("Sum of array elements: "+sum);
	}

}
