package Array06Nov;

import java.util.Arrays;

public class IntArray {

	public static void main(String[] args) {
		
		int ar []=new int [5];
		
		ar[0]=50;
		ar[1]=30;
		ar[2]=20;
		ar[3]=40;
		ar[4]=10;
		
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
