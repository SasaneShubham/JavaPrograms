package LogicalProgram;

public class Ex11FindTotalNoOfAlphabetNumSpaceInString {

	public static void main(String[] args) {
		
		String str="Shubh@#@  --432 23";
		int countnum=0;
		int countAlphabet=0;
		int countSPLChar=0;
		int countwhiteSpace=0;
		
		for(int i=0;i<=str.length()-1;i++) {
			
			char s1 = str.charAt(i);
			if(Character.isLetter(s1)) {
				countAlphabet++;
			}
			else if (Character.isDigit(s1)) {
				countnum++;
				
			}
			else if (Character.isWhitespace(s1)) {
				countwhiteSpace++;
			}
			else {
				countSPLChar++;
			}
		}
		System.out.println("Alphabet: "+countAlphabet );
		System.out.println("Number: "+countnum );
		System.out.println("SplChar: "+countSPLChar );
		System.out.println("Space: "+countwhiteSpace );

		
		
	}
}
