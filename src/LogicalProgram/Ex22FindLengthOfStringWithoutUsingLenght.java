package LogicalProgram;

public class Ex22FindLengthOfStringWithoutUsingLenght {

	public static void main(String[] args) {
		
		
		String str="Shubham Sasane";
		
		int count=0;
		
		for( Object abc:str.toCharArray()) {
			
			count++;
		}
		System.out.println(count);
	}
}
