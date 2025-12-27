package AccessSpecifier1;

public class ProtectedAccess {

	protected int a;
	protected int b;
	
	protected ProtectedAccess(){
		
		a=20;
		b=50;
	}
	
	protected void mul() {
		System.out.println(a*b);
	}
	
	public static void main(String[] args) {
		
		ProtectedAccess p1=new ProtectedAccess();
		p1.mul();
	}
}
