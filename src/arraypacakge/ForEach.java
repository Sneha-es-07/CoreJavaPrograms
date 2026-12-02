package arraypacakge;

public class ForEach {

	public static void main(String[] args) {

		int[] arr= {1,2,3,4,5};
		
		for(int num:arr) {
			num=5;  //local variable 'num', not the array elements
					// here, num is just a copy of the array element's value. changing id doesn't 
					// update the actual array
			System.out.println(num);
		}

	}

}
