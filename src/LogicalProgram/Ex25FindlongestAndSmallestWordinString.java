package LogicalProgram;

public class Ex25FindlongestAndSmallestWordinString {

	public static void main(String[] args) {
		
		String str=" I love me and my country";
		
		String[] s = str.trim().split(" ");
		
		String longest=s[0];
		String smallest=s[0];
		
		for(int i=0;i<s.length;i++) {
			
			if(s[i].length() > longest.length()) {
				longest=s[i];
				
			}
			if(s[i].length() < smallest.length()) {
				smallest=s[i];
				
			}
		}
		System.out.println("longest=" + longest);
		System.out.println("smallest=" + smallest);
	}
}
