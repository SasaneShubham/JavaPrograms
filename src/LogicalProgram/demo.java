package LogicalProgram;

import java.util.LinkedHashSet;

public class demo {

	 public static void main(String[] args) {
	  
		 
			String str="Shubh@#@  --432 23";

			
			int countAlphabet=0;
			int countNum=0;
			int space=0;
			int splChar=0;
			
			for(int i=1;i<=str.length()-1;i++) {
			
				char s1 = str.charAt(i);
				
				if(Character.isLetter(s1)) {
					countAlphabet++;
				}
				else if(Character.isDigit(s1)) {
					countNum++;
					
				}
				else if(Character.isWhitespace(s1)) {
					space++;
				}
				else {
					splChar++;
					
				}
				
				
			}
			System.out.println(countAlphabet);
			System.out.println(countNum);
			System.out.println(space);
			System.out.println(splChar);
			
	 }
}
