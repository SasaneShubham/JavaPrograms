package LogicalProgram;

public class Ex5ReverseNumber {

	public static void main(String[] args) {
		
		int org=1234;
		
		int revNum=0;
		
		for(int i =org;i>0;i=i/10) {
			
			int rem=i%10;
			revNum=revNum * 10 + rem;
			
			
			
		}
		System.out.println(revNum);
	}
}
