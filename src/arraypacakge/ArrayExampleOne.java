package arraypacakge;

public class ArrayExampleOne {

	public static void main(String[] args) {

		int[] array= {23,5,78,0,-2,4,-12,73,0,-89,-34};
		
		int positiveCount=0;
		int negativeCount=0;
		int ZeroCount=0;
		
		for(int num:array) {
			if(num<0) {
				negativeCount++;
			}else if(num>0) {
				positiveCount++;
			}else {
				ZeroCount++;
			}
		}
		System.out.println("No of Positive Numbers"+ positiveCount);
		System.out.println("No of Positive Numbers"+ negativeCount);
		System.out.println("No of Positive Numbers"+ ZeroCount);
	}

}
