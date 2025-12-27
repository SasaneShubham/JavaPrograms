package Collections;

import java.util.Iterator;
import java.util.TreeSet;

public class Ex06TreeSet {

	public static void main(String[] args) {
		
		TreeSet<Object> v=new TreeSet<Object>();
		
		    v.add("Shubham");
			v.add("Rahul");
			v.add("Harshad");
			v.add("Gaurav");
			v.add("Pradnya");
			v.add("Riddhi");
			//v.add(null);
			v.add("Shubham");
			
			System.out.println(v);
			System.out.println(v.isEmpty());
			System.out.println(v.contains("Shubham"));
			
			
			
			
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
