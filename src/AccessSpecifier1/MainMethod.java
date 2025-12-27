package AccessSpecifier1;

public class MainMethod {

	public static void main(String[] args) {
		
		DefaultAccess d=new DefaultAccess();
		d.mul();
				
		PublicAccess p2=new PublicAccess();
		p2.mul();
		
		ProtectedAccess p1=new ProtectedAccess();
		p1.mul();
		
	}  
	
	
	
	
	
}
