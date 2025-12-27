package Methods02Nov;

public class NonStaticMethod {

	public void mul()
	{

		int a=12;
		int b=3;
		
		System.out.println("mul: "+(a*b));
	}
	
	public void div()
	{

		int a=12;
		int b=3;
		
		System.out.println("div: "+(a/b));
	}
	public static void main(String[] args) {
		
		NonStaticMethod nm=new NonStaticMethod();
		nm.mul();
		nm.div();
		
		DiffClass diff=new DiffClass();
		diff.address();
		
		
		
	}
}
