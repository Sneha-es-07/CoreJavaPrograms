package arraypacakge;

public class CommandLineArgument {

	public static void main(String[] args) {

		System.out.println("Your first argument is:"+args[0]);
		
		for(String str:args) {
			System.out.println(str);
		}
		
	}

}
