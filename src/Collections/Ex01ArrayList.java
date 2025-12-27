package Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Ex01ArrayList {

	public static void main(String[] args) {
		
		ArrayList<Object> ar=new ArrayList<Object>();
		
		ar.add("Shubham");
		ar.add('A');
		ar.add(null);
		ar.add(34.45f);
		ar.add(45);
		ar.add(null);
		ar.add("Shubham");
		
		System.out.println(ar);
		System.out.println(ar.size());
		System.out.println(ar.contains(null));
		System.out.println(ar.indexOf(45));
		System.out.println(ar.lastIndexOf(null));
		System.out.println(ar.get(4));
		System.out.println(ar.isEmpty());
		
	    ar.set(3, 98.99f);
	    System.out.println(ar);
	    
	    ar.add(4, "Sasane");
	    System.out.println(ar);
	    
	    ar.remove(4);
	    System.out.println(4);
	    
	    System.out.println("_____________________________________");
	    
	    Iterator<Object> itr=ar.iterator();
	    while(itr.hasNext()) {
	    	System.out.println(itr.next());
	    }
	    System.out.println("_____________________________________");
	
	    ListIterator<Object> list=ar.listIterator();
	    while(list.hasNext()) {
	    	System.out.println(list.next());
	    }
	   System.out.println("_____________using for loop________________________");
	   
	   
	    for(int i=0;i<=ar.size()-1;i++) {
	    	
	    	System.out.println(ar.get(i));
	    }
	    
	    System.out.println("________________Using For each loop_____________________");
	    
	    for(Object AL:ar) {
	    	System.out.println(AL);
	    }
	    
	    
	}
}
