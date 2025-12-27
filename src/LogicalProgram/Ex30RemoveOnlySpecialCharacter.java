package LogicalProgram;

public class Ex30RemoveOnlySpecialCharacter {

	public static void main(String[] args) {
		
		String str="Shubh@#@  --432 23";
		
		String s1 = str.replaceAll("[^a-zA-Z0-9]", "");
		
		System.out.println(s1);
	}
}
