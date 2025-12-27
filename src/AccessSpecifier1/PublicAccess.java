package AccessSpecifier1;

public class PublicAccess {

	public int a;
	public int b;
	
	public PublicAccess(){
		
		a=10;
		b=30;
	}
	
	public void mul() {
		System.out.println(a*b);
	}
	
	public static void main(String[] args) {
		
		PublicAccess p1=new PublicAccess();
		p1.mul();
	}
}
