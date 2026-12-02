package methodpacakge;

public class MethodDemo {

	void show() {

		System.out.println("Inside show method");

	}

	String display() {

		return "Inside display method";

	}

	void add(int a, int b, int c) {
		int sum = a + b + c;
		System.out.println("Sum :" + sum);
	}

	double sum(int a, int b) {
		int sum = a + b;
		return sum;

	}

	public static void main(String[] args) {
		
		MethodDemo demo=new MethodDemo();
		
		demo.show();
		System.out.println(demo.display());
		demo.add(25, 25, 50);
		double value=demo.sum(25,250);
		System.out.println("Double sum: "+value);
	}

}
