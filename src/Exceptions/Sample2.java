package Exceptions;

public class Sample2 {

	public static void main(String[] args) {
		
		String ar[]= {"Shubham", "Harshad", "Gaurav", "Raghav"};
		
		try {
		System.out.println(ar[4]);
	}
		catch (ArrayIndexOutOfBoundsException abc) {
			System.out.println("ArrayIndexOutOfBoundsException handled");
		}
		
		System.out.println(ar[2]);
	}
}
