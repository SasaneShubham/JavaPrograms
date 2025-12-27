package LogicalProgram;

public class Ex15GetOnlyNumberFromString {

public static void main(String[] args) {
		
		String s="5abcd123xyz #";
		String str="";
		
		for(int i=0;i<=s.length()-1;i++) {
			
			char str1 = s.charAt(i);
			
			if(Character.isDigit(str1)) {
				
				str=str+str1;
			}
		
		}
		System.out.print(str);
	}
}
