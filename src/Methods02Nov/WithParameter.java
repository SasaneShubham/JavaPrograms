package Methods02Nov;

public class WithParameter {

public static void info(String FN , String LN, String MN) {
		
		System.out.println("First Name :"+FN);
		System.out.println("Last  Name :"+LN);
		System.out.println("Middle Name :"+MN);
		
	}
	
	public void extraInfo(int rollno, char grade, int marks) {
		
		System.out.println("rollno :"+rollno);
		System.out.println("grade :"+grade);
		System.out.println("marks :"+marks);
		
	}
	
	public static void main(String[] args) {
		
		WithParameter.info("Shubham ", "Sasane " , "Anil" );
		
		WithParameter para=new WithParameter();
		para.extraInfo(89, 'A', 98);
		
	}
}
