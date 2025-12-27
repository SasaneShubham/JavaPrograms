package Collections;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class Ex03LinkedList {

	public static void main(String[] args) {
		
	
	LinkedList<Object> v=new LinkedList<Object>();
	
	v.add("Shubham");
	v.add('A');
	v.add(null);
	v.add(34.45f);
	v.add(45);
	v.add(null);
	v.add("Shubham");
	
	System.out.println(v);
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
	
	ListIterator<Object> list=v.listIterator();
	while(list.hasNext()) {
		System.out.println(list.next());
	}

	System.out.println(" _____________Reverse ____________");
	Collections.reverse(v);
	for(Object s1:v)
	{
		System.out.println(s1);
	}
	
	Collections.reverse(v);
	System.out.println(v);
	}
	
	
	
	
}
