package LogicalProgram;

import java.util.LinkedHashSet;

public class Ex8RemoveDuplicateCharacterFromString {

	public static void main(String[] args) {
		
		String str="abcdaeba";
		
		LinkedHashSet <Character>set=new LinkedHashSet<>();
		
		for(int i=0;i<=str.length()-1;i++) {
			
			set.add(str.charAt(i));
		}
		String newStr="";
		
		for(Character s3:set) {
			newStr=newStr+s3;
		}
		System.out.println(newStr);
	}
}
