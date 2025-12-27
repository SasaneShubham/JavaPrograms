package LogicalProgram;

public class Ex26CapitalizeFirstLetterInString {

	 public static void main(String[] args) {

	        String str = "i love my country";
	        String[] words = str.split(" ");

	        for (int i = 0; i < words.length; i++) {
	            words[i] = words[i].substring(0,1).toUpperCase() + words[i].substring(1);
	        }

	        System.out.println(String.join(" ", words));
	       
	    }
}
