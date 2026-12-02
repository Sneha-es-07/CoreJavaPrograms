package arraypacakge;

import java.util.Arrays;

public class SimpleArray {

	public static void main(String[] args) {
		
		int[] anArray=new int[5];
		
		int[] array= {10,20,30,40,50};
		
		String[] arr= {"a","b","c","1","2","3"};  //static variable 
		
		for(int i=0;i<array.length;i++) {
			System.out.println(array[i]);
		}
		
		for(int i=0;i<array.length;i++) {
			System.out.println(arr[i]);
		}
		
		
		System.out.println(Arrays.toString(anArray));
//		System.out.println(Arrays.toString(arr));
	
	}

}
