package Collections;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

public class Ex05LinkedHashSet {

	public static void main(String[] args) {
		
		LinkedHashSet <Object> v=new LinkedHashSet<Object>();
		 
		    v.add("Shubham");
			v.add('A');
			v.add(null);
			v.add(34.45f);
			v.add(45);
			v.add(null);
			v.add("Shubham");
			
			System.out.println(v);
			System.out.println(v.isEmpty());
			System.out.println(v.contains("Shubham"));
			
			v.remove(4);
			System.out.println(v);
			
			System.out.println("Use for loop__________");
			for(int i=0;i<=v.size()-1;i++) {
				System.out.println(v);
			}
			
			System.out.println("______________________________");
			
			for(Object VR:v) {
				System.out.println(VR);
			}
			
			System.out.println("______________________________");

			Iterator<Object> itr=v.iterator();
			while(itr.hasNext()) {
				System.out.println(itr.next());
			}
			
	}
		
		
	
}
