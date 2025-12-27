package LogicalProgram;

public class Ex13ReverseStringWithoutUsingStringClass {

	public static void main(String[] args) {
		
		StringBuffer s1=new StringBuffer("abcde");
		System.out.println(s1);
		System.out.println(s1.reverse());
		
		StringBuilder s2=new StringBuilder("123456");
		System.out.println(s2);
		System.out.println(s2.reverse());
	}
}
