package LogicalProgram;

public class Ex27CapitalizeLastLetterInString {

	

	public static void main(String[] args) {

        String str = "i love my country";
        String[] words = str.split(" ");

        for (int i = 0; i < words.length; i++) {
            int len = words[i].length();
            words[i] = words[i].substring(0, len - 1) + words[i].substring(len - 1).toUpperCase();
        }

        System.out.println(String.join(" ", words));
    }
	
	
}
