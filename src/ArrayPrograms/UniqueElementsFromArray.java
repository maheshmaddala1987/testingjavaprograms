package ArrayPrograms;

import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class UniqueElementsFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {2,4,5,4,6,8,9,5};
		
		 Map<Integer, Integer> counts = new HashMap<>();
	        
	        for (int num : arr) {
	            counts.put(num, counts.getOrDefault(num, 0) + 1);
	        }
	        
	        for (int num : arr) {
	            if (counts.get(num) == 1) {
	                System.out.print(num + " ");
	                
	            }
	        }
	        
	        System.out.println("===================================");

	// Approach 2
		
		 Set<Integer> set = new LinkedHashSet<>();
		 
		 for(int num : arr) {
			 set.add(num);
		 }
		 
		 System.out.println(set);
		 
		 
    //  Model 3
		 int[] unique = Arrays.stream(arr).distinct().toArray();
	        
	     System.out.println(Arrays.toString(unique));
		
	
	
	
	
	
	}

}
