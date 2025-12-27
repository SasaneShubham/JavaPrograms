package Exceptions;

public class Sample3 {

	public static void main(String[] args) {
		
		String a="Shubham";
		
		try {
		System.out.println(a.charAt(9));
	} 
		catch(StringIndexOutOfBoundsException abc) {
			
			System.out.println("StringIndexOutOfBoundsException handled");
		}
		System.out.println(a.charAt(3));
}

}