package arraypacakge;

public class ArrayExampleThree {

	public static void main(String[] args) {
		
		int[] array= {3,67,90,7,12,4,6,44,77,8,10};
		
		
		System.out.println("Prime number");
		
		for(int num:array) {
			if(num<0) {
				continue;
			}
			
			boolean isPrime=true;
			
			for(int i=2;i<num;i++) {
				if(num%i==0) {
					isPrime=false;
					break;
				}
			}
			if(isPrime) {
				System.out.println(num+" ");
			}
		}
		
	}

}
