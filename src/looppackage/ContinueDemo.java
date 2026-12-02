package looppackage;

public class ContinueDemo {

	public static void main(String[] args) {
		for(int i=1;i<=10;i++) {
			if(i%2==0) {  //if the number is even skip and continue
				continue;
			}
			System.out.println(i);  // print odd numbers only
		}

	}

}
