package AccessSpecifier1;

public class PrivateAccess {

	private int a;
	
	private PrivateAccess(){
		
		a=20;
	}
	private void square() {
		
		System.out.println(a*a);
	}
	
    public static void main(String[] args) {
		
		PrivateAccess p=new PrivateAccess();
		p.square();
	}  
}
