package Array06Nov;

import java.util.Arrays;

public class StringArray {

	public static void main(String[] args) {
		
		String ar[]=new String[5];
		
		ar[0]="Shubham";
		ar[1]="Akash";
		ar[2]="Rahul";
		ar[3]="Harshad";
		ar[4]="Gaurav";
		
		System.out.println(ar.length);
		System.out.println(ar[3]);
		
		
		
		for(int i=0 ;i<=ar.length-1;i++) {
			System.out.println(ar[i]);
		}
		
		for(int i=ar.length-1;i>=0;i--) {
			System.out.println(ar[i]);
		}
		
		Arrays.sort(ar);
		
		System.out.println("Ass order");
		
		for(int i=0 ;i<=ar.length-1;i++) {
			System.out.println(ar[i]);
		}
		System.out.println("desc order");
		
		for(int i=ar.length-1;i>=0;i--) {
			System.out.println(ar[i]);
		}
		
		}
	} 
	

