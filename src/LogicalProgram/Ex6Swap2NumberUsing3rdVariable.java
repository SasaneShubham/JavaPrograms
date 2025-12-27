package LogicalProgram;

public class Ex6Swap2NumberUsing3rdVariable {

	public static void main(String[] args) {

		int first=10;
		int second=20;
		int temp;


		System.out.println("before swap");
		System.out.println("First No=" +first );
		System.out.println("Second No=" +second );

		temp=first;
		first=second;
		second=temp;

		System.out.println("after swap");
		System.out.println("First No=" +first );
		System.out.println("Second No==" +second );
	}
}
