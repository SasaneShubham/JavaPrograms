package Array06Nov;

import java.util.Arrays;

public class StringDeclarationInitialization {

	public static void main(String[] args) {
		
		String ar[]= {"Shubham", "Riddhi", "Mayur", "Gaurav", "Pradnya"};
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
		
		System.out.println("Asc order______");
		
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
