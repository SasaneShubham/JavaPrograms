package Array06Nov;

public class MultiDimensional3 {

	public static void main(String[] args) {
		
          	//  0  1  2
			//0 10 20 30
			//1 40 50 60
		
		int ar [][]= {{87,34,64}, {23,74,35}};
		
	
		
		System.out.println(ar.length);
		//System.out.println(ar[1][2]);
		
		for(int i=0;i<=1;i++) {
			
			for(int j = 0; j<=2;j++) {
				
				System.out.print(ar[i][j]+ "  ");
			}
			System.out.println();
			
		}
	}
}
