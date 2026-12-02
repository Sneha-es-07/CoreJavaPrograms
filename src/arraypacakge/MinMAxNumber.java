package arraypacakge;

import java.util.Scanner;

public class MinMAxNumber {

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
		
		int min=array[0];
		int max=array[0];
		
		for(int i=0;i<size;i++){
			if(array[i]<min) {
				min=array[i];
			} else {
				max=array[i];
			}
		}
		
		System.out.println("Largest elemet "+max);
		System.out.println("Largest elemet "+min);
		sc.close();
	}

}
