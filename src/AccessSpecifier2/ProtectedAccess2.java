package AccessSpecifier2;

import AccessSpecifier1.ProtectedAccess;

public class ProtectedAccess2 extends ProtectedAccess{

	protected int i;
	
	ProtectedAccess2(){
		
		i=40;
	}
	protected void squareOFNum() {
		
		System.out.println(i*i);
	}
	

	public static void main(String[] args) {
		
	
		
		ProtectedAccess2 p2=new ProtectedAccess2();
		p2.squareOFNum();
		p2.mul();
		
		
	}
}
