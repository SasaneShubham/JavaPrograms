package Collections;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class Ex02Vector {

	public static void main(String[] args) {
		
		Vector<Object> v=new Vector<Object>();
		
		v.add("Shubham");
		v.add('A');
		v.add(null);
		v.add(34.45f);
		v.add(45);
		v.add(null);
		v.add("Shubham");
		
		System.out.println(v);
		System.out.println(v.size());
		System.out.println(v.isEmpty());
		System.out.println(v.indexOf(null));
		System.out.println(v.lastIndexOf(null));
		System.out.println(v.contains("Shubham"));
		System.out.println(v.get(4));
		
		v.set(4, 98.34f);
		System.out.println(v);
		
		v.add(4, "Sasane");
		System.out.println(v);
		
		v.remove(4);
		System.out.println(v);
		
		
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
		
		System.out.println("______________________________");

		
		Enumeration<Object> e=v.elements();
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
		
		System.out.println("______________________________");

		ListIterator<Object> list=v.listIterator();
		while(list.hasNext()) {
			System.out.println(list.next());
		}
		
		
		
	}
}
