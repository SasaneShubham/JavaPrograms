package Exceptions;

public class Sample5 {

	public static void main(String[] args) {

		int a=10;
		int b=0;



		try {
			System.out.println(a/b);
		} 
		catch(ArithmeticException handled) {

			System.out.println("ArithmeticException handled");
		}
		catch (ArrayIndexOutOfBoundsException abc) {
			System.out.println("ArrayIndexOutOfBoundsException handled");
		}
		catch(StringIndexOutOfBoundsException abc) {

			System.out.println("StringIndexOutOfBoundsException handled");
		}

		System.out.println("Shubham");
	}
}
