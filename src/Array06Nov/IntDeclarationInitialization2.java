package Array06Nov;

import java.util.Arrays;

public class IntDeclarationInitialization2 {

	public static void main(String[] args) {
		
		int ar[]= {54,43,23, 75,13};
		System.out.println(ar.length);
		System.out.println(ar[3]);
		
		System.out.println("Using For loop");
		
		for(int i=0 ;i<=ar.length-1;i++) {
			System.out.println(ar[i]);
		}
		
		System.out.println("Revrse order");
		
		for(int i=ar.length-1;i>=0;i--) {
			System.out.println(ar[i]);
		}
		

		
		Arrays.sort(ar);
		
		System.out.println("Asc order______");
		
		for(int i=0 ;i<=ar.length-1;i++) {
			System.out.println(ar[i]);
		}
		System.out.println("desc order");
		
		for(int i=ar.length-1;i>=0;i--) {
			System.out.println(ar[i]);
		}
		
		
	}
}
