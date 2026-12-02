package operatorspack;

public class ConditionOperator {

	public static void main(String[] args) {
		int num=10;
		int result;
		String resultOne;
		boolean resultTwo;
		
		result=(num==1)?20:30;
		System.out.println("value of the result= "+result);
		
		resultOne=(num==10)? "num is 10" : "num is not 10";
		System.out.println("value of the result= "+resultOne);
		
		resultTwo=(num==10)?true:false;
		System.out.println("value of the result= "+resultTwo);
	}

}
