package looppackage;

public class ForLoopExample {

	public static void main(String[] args) {
		
//		int i=1;   		//i declared and initialized elsewhere
//		for(;i<=5;i++) {
//			System.out.println(i);
//		}
		
		//skipping condition
//			int i=1;
//			 for(;;i++) {  //skipping condition(infinite loop)
//				 if(i<5) {
//					 break;   //(break added manually)
//				 }
//				 System.out.println(i);
//			 }
		
		//skipping iteration

		for(int i=1;i<=5;) {
			System.out.println(i);
			i++;
		}
		
	}

}
