package arraypacakge;

import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		int[] array;
		int size;
		
		System.out.println("Enter the size of an array: ");
		size=sc.nextInt();
		
		array=new int[size];
		
		System.out.println("Enter the  array elemets: ");
		for(int i=0;i<size;i++) {
			array[i]=sc.nextInt();
		}
		
		int start=0;
		int end=array.length-1;
		
		while(start<end) {
			int temp=array[start];
			array[start]=array[end];
			array[end]=temp;
			
			start++;
			end--;
		}
		
		System.out.println("Reverse array: ");
		for(int i=0;i<size;i++) {
			System.out.print(array[i]+" ");
		}
		sc.close();
	}

}
