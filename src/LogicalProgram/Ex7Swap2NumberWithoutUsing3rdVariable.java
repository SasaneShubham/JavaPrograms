package LogicalProgram;

public class Ex7Swap2NumberWithoutUsing3rdVariable {

	public static void main(String[] args) {

		int num1=20;
		int num2=10;
		int temp;


		System.out.println("before swap");
		System.out.println("First No=" +num1 );
		System.out.println("Second No=" +num2 );

		num1=num1+num2;
		num2=num1-num2;
		num1=num1-num2;
		
		System.out.println("after swap");
		System.out.println("First No=" +num1 );
		System.out.println("Second No=" +num2 );
		
	}
}
