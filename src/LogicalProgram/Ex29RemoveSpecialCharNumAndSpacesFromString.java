package LogicalProgram;

public class Ex29RemoveSpecialCharNumAndSpacesFromString {

	public static void main(String[] args) {
		
		String str="Shubh@#@  --432 23";
		
		String s1 = str.replaceAll("[^a-zA-Z]", "");
		
		System.out.println(s1);
	}
}
