package LogicalProgram;

public class Ex28FindLenghtOfEachWordInString {

	  public static void main(String[] args) {

	        String str = "I love my country";
	        String[] words = str.split(" ");

	        for (int i = 0; i < words.length; i++) {
	            System.out.println(words[i] + " = " + words[i].length());
	        }
	    }
}
