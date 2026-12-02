package arraypacakge;

public class MultiDArray {

	public static void main(String[] args) {

		String name[][]= {
				{"Mr.","Mrs.","Ms."},
				{"Arun","Priya"}
		};
		
//		System.out.println(name[0][0]+name[1][0]);
//		System.out.println(name[0][1]+name[1][1]);
//		System.out.println(name[0][2]+name[1][1]);
				
		for(int r=0;r<2;r++) {
			for(int c=0;c<2;c++) {
				System.out.print(name[r][c]+"\t");
			}
			System.out.println();
		}
	}

}
