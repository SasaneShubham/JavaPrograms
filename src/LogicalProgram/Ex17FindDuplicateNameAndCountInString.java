package LogicalProgram;

public class Ex17FindDuplicateNameAndCountInString {

	public static void main(String[] args) {

	    String str = "My my name is is is Shubham Shubham Sasane";

	    String[] s = str.split(" ");

	    for (int i = 0; i < s.length; i++) {
	        int count = 0;

	        for (int j = 0; j < s.length; j++) {
	            if (s[i].equalsIgnoreCase(s[j])) {
	                count++;
	            }
	        }

	        if (count > 1) {
	            System.out.println(s[i] + " " + count);
	        }
	    }
	}
}
