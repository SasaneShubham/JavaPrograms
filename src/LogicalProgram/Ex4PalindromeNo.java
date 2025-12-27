package LogicalProgram;

public class Ex4PalindromeNo {

public static void main(String[] args) {
		
		String org="12321";
		
		String rev="";
		
		for(int i=org.length()-1;i>=0;i--) {
			
			rev=rev+org.charAt(i);
			
		}
		        
				System.out.println(rev);
				
				
		if(org.equals(rev)) {
			System.out.println("Given no. is palindrome no");
		}
		else {
			System.out.println("Given no. is not palindrome no"); 
			
		}
				
		
	}
}
