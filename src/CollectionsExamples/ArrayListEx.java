package CollectionsExamples;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> al = new ArrayList<>();
		al.add("mahesh");
		al.add("raju");
		al.add("prasanth");
		al.add("siva");
		al.add(1,"rakesh");
		
		System.out.println("======================== ArralyList Methods +++++++++++++++++++ ");
		System.out.println(al.get(2));
		System.out.println(al.getFirst());
		System.out.println(al.getLast());
		System.out.println(al.getClass());
		System.out.println(al.size());
		
		System.out.println("======================== ArralyList - for loop +++++++++++++++++++ ");
		
		 for (int i = 0; i < al.size(); i++) {
	            System.out.println(al.get(i));
	        }
		
		
		System.out.println("======================== ArralyList - for each  +++++++++++++++++++ ");
		for(String s : al) {
			System.out.println(s);
		}
		
		System.out.println("======================== ArralyList - Iterator +++++++++++++++++++ ");
		Iterator<String> itr = al.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		System.out.println("============ streams =======================");
		al.stream().forEach(System.out::println);
		
		System.out.println("======================== listIterator +++++++++++++++++++ ");
		ListIterator<String> liItr = al.listIterator();
		while(liItr.hasNext()) {
			System.out.println(liItr.next());
		}
		
		while(liItr.hasPrevious()) {
			System.out.println(liItr.previous());
		}
		
		
	}

}
