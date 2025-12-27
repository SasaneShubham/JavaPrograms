package StringClass;

public class Sample1 {

	public static void main(String[] args) {
		
		String a="Infinity";
		String b="INFINITY";
		String c="";
		String e="Pune City";
		String f="City";
		String g="Nashik City";
		
		
		System.out.println(a.toUpperCase());
		System.out.println(a.toLowerCase());
		System.out.println(c.isEmpty());
		System.out.println(a.equals(b));
		System.out.println(a.equalsIgnoreCase(b));
		System.out.println(e.contains(f));
		System.out.println(e.contains(g));
		System.out.println(e.startsWith(f));
		System.out.println(e.endsWith("City"));
		System.out.println(a.indexOf("i"));
		System.out.println(a.lastIndexOf("i"));
		System.out.println(a.charAt(5));
		System.out.println(b.concat(e));
		System.out.println(a.substring(4));
				
//		INFINITY
//		infinity
//		true
//		false
//		true
//		true
//		false
//		false
//		true
//		3
//		5
//		i
//		INFINITYPune City
//		nity

	}
}
