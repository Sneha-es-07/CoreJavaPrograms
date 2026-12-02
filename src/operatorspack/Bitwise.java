package operatorspack;

public class Bitwise {

	public static void main(String[] args) {
		int numOne=12;
		int numtwo=25;
		
		System.out.println(Integer.toBinaryString(numOne)+" & | ^ "+Integer.toBinaryString(numtwo));
		
		System.out.println(numOne&numtwo);  //bitwise AND
		System.out.println(numOne|numtwo);  //bitwise OR
		System.out.println(numOne^numtwo);  //bitwise XOR
	

	}

}
