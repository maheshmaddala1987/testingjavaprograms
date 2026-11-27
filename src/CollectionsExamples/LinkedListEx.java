package CollectionsExamples;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<String> ll = new LinkedList<>();
		ll.add("mahesh");
		ll.add("siva");
		ll.add("prasanth");
		ll.add("nitish");
		ll.add(2,"suresh");
		
		System.out.println(ll.get(0));
		System.out.println(ll.getFirst());
		System.out.println(ll.getLast());
		System.out.println(ll.getClass());
		System.out.println(ll.size());
		
		
		for(String s : ll) {
			System.out.println(s);
		}
		
		
		Iterator<String> itr = ll.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		for(int i=0;i<ll.size();i++) {
			System.out.println(ll.get(i));
		}
		
		ll.stream().forEachOrdered(System.out::println);
		
		  /* Using While Loop*/
	      System.out.println("**While Loop**");
	      int num = 0;
	      while (ll.size() > num) {
		  System.out.println(ll.get(num));
		  num++;
	      }
	      
	      
	      ListIterator<String> litr = ll.listIterator();
	      while(litr.hasNext()) {
	    	  System.out.println(litr.next());
	      }
	      
	      while(litr.hasPrevious()) {
	    	  System.out.println(litr.previous());
	      }
	      
	      ll.remove("siva");
	      
	      System.out.println("--------------------- printing elements after remove the value from LinkedList ------------");
	      for(String s : ll) {
				System.out.println(s);
			}
	}

}
