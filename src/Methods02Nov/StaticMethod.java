package Methods02Nov;

public class StaticMethod {

	public static void add() {
		
		int a=33;
		int b=33;
		
		System.out.println("add :"+(a+b));
	}
	
	public static void sub() {
		
		int a=90;
		int b=45;
		
		System.out.println("sub :"+ (a-b));
	}
	
	public static void main(String[] args) {
		
		StaticMethod.add();
		StaticMethod.sub();
		DiffClass.name();
		
	}
}
