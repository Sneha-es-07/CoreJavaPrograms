package looppackage;

public class InfititeLoop {

	public static void main(String[] args) {
		int i=0;
		while(true) {
			if(i==1000) {
				break;
			}
			System.out.println(i);
			i++;
		}

	}

}
