package methodpacakge;

import java.util.Scanner;

class studentDetails{
	
	String name;
	int rollNo;
	double[] marks;
	
	
	public studentDetails(String name, int rollNo, double[] marks) {
		super();
		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
	}

	double totalMark() {
		double total=0.0;
		for(double num:marks) {
			total+=num;
		}
		return total;
	}
	double avgMark() {
		return totalMark()/marks.length;
	}
	void displayDetails() {
		System.out.println("Name: "+name);
		System.out.println("RollNo: "+rollNo);
		System.out.println("TotalMArk: "+totalMark());
		System.out.println("Avgerage mark: "+avgMark());
	}
	void displayresult() {
		boolean pass=true;
		
		for(double num:marks) {
			if(num<35) {
				pass=false;
				System.out.println("Failed...");
				break;
			}
		}
		if(pass) {
			System.out.println("passed....");
			double avg=avgMark();
			if(avg>=90) {
				System.out.println("A");
			}else if(avg>=70) {
				System.out.println("B");
			}else if(avg>=50) {
				System.out.println("C");
			}else {
				System.out.println("D");
			}
			
		}
		
	}
 
}



public class Result {


	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		double[] marks=new double[5];
		
		System.out.println("Enter the name");
		String name=sc.next();
		System.out.println("Enter the roll no");
		int no=sc.nextInt();
		System.out.println("Enter the marks of 5 subjects");
		for(int i=0;i<5;i++) {
			 marks[i] =sc.nextDouble();
		}
		
		studentDetails studOne=new studentDetails(name,no,marks);
		
		studOne.displayDetails();
		studOne.displayresult();
	
		sc.close();

	}

}
