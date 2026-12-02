package variablespack;

public class LocalVariablesDemo {

	// user defined parameterized method
	public void add(int a, int b) {
		int sum = a + b;
		System.out.println("Sum=" + sum);
	}
	void sub(int a,int b) {
		int x=a;
		int y=b;
		System.out.println("Subtraction= "+(x-y));
	}
	void mul(int a,int b) {
		int x=a;
		int y=b;
		System.out.println("multiplication= "+x*y);
	}
	//non-static block = starts execute when the  object is created
	{
		int x=100;
		System.out.println(x);
	}

	public static void main(String[] args) {
		LocalVariablesDemo demo=new LocalVariablesDemo();
		demo.add(100,120);
		demo.sub(100, 25);
		demo.mul(14, 15);
	}

}
