
package LogicalProgram;

public class Ex3ReverseString {

	public static void main(String[] args) {

		String org="abcde";

		String rev="";

		for(int i=org.length()-1;i>=0;i--) {

			rev=rev+org.charAt(i);

		}
		System.out.println(org);
		System.out.println(rev);
	}
}
