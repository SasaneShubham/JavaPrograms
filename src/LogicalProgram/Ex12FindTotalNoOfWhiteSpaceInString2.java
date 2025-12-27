package LogicalProgram;

public class Ex12FindTotalNoOfWhiteSpaceInString2 {

	public static void main(String[] args) {
		
		String str="a b c d";
		
		int count=0;
		
		
		for(int i=0;i<=str.length()-1;i++) {
			
			char space = str.charAt(i);
			
			if(Character.isWhitespace(space)) {
				
				count++;
			}
			
		}
		System.out.println(count);
		
	}
}
