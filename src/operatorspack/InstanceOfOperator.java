package operatorspack;

class Employee{}

public class InstanceOfOperator {
	
	public static void main(String[] args) {
		
		String str = "Welcome";
		
		Employee obj = new Employee();
		
		System.out.println("Is str an object(Instace) of String => "+(str instanceof String));
		
		System.out.println("Is obj an object(Instace) of Employee => "+(obj instanceof Employee));
	}

}
