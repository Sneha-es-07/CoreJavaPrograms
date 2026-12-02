package methodpacakge;

public class CallByValue {
	
	int change(int a) {
		return a+10;
	}

	public static void main(String[] args) {
	
		int num=10;
		
		CallByValue obj=new CallByValue();
		
		System.out.println(obj.change(num)); 

	}

}
