package Array06Nov;

import java.util.Arrays;

public class CharArray {
	
	public static void main(String[] args) {
		

		char [] ar=new char[5]; 
		
		ar[0]='D';
		ar[1]='X';
		ar[2]='C';
		ar[3]='H';
		ar[4]='K';
		
		System.out.println(ar[3]); //40
		
		System.out.println(ar.length); //5
		
		System.out.println("Print all using for loop");
		
		for(int i=0; i<=ar.length-1;i++) {
			System.out.println(ar[i]);
		}
		
		System.out.println("Print all in reverse order using for loop");
		
		for(int i=ar.length-1 ;i>=0;i--) {
			System.out.println(ar[i]);
			
		}
		Arrays.sort(ar);
		
		System.out.println("in ascending order");
		
		for(int i=0; i<=ar.length-1;i++) {
			System.out.println(ar[i]);
		}
		
	    System.out.println("in descending order");
		
	    for(int i=ar.length-1 ;i>=0;i--) {
			System.out.println(ar[i]);
			
		}
	}

	
	

}

