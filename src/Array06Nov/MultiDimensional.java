package Array06Nov;

public class MultiDimensional {

	public static void main(String[] args) {
		
          	//  0  1  2
			//0 10 20 30
			//1 40 50 60
		
		int ar [][]=new int [2][3];
		
		ar[0][0]=87;
		ar[0][1]=34;
		ar[0][2]=64;
		ar[1][0]=23;
		ar[1][1]=74;
		ar[1][2]=35;
		
		System.out.println(ar.length);
		System.out.println(ar[1][2]);
		
		for(int i=0;i<=1;i++) {
			
			for(int j = 0; j<=2;j++) {
				
				System.out.print(ar[i][j]+ "  ");
			}
			System.out.println();
			
		}
	}
}
