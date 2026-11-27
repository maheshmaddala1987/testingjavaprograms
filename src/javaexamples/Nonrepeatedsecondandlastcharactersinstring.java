package javaexamples;

import java.util.LinkedHashMap;
import java.util.Map;

public class Nonrepeatedsecondandlastcharactersinstring {

	public static void main(String[] args) {
		 String s = "prasanthreddy";
	        Map<Character, Integer> map = new LinkedHashMap<>();

	        for (char ch : s.toCharArray()) {
	        	map.put(ch, map.getOrDefault(ch, 0) + 1);
	        }

	        int nonRepeatedCount = 0;
	        Character second = null;
	        Character last = null;

	        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
	        	
	        	//System.out.println(entry.getValue());
	        	
	        	//System.out.println(entry.getKey());
	        	
	        	   if (entry.getValue() > 1) {
	                   System.out.println(entry.getKey() + " = " + entry.getValue());
	               }
	        	
	        	
	        	
	            if (entry.getValue() == 1) {
	                nonRepeatedCount++;

	                if (nonRepeatedCount == 2) {
	                    second = entry.getKey();
	                }

	                last = entry.getKey();
	            }
	        }

	        System.out.println("Second non-repeated character: "
	                + (second == null ? "None" : second));
	        System.out.println("Last non-repeated character: "
	                + (last == null ? "None" : last));

	}

}
