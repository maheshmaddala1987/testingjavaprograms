package ArrayPrograms;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PrintSecondAndLastUniqueCharactersFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s ="Automation testing";
		
		String str = s.toLowerCase();
		
		char charArray[]= str.toCharArray();
		
		Map<Character,Integer> map = new LinkedHashMap<>();
		for(char ch : charArray) {
			
			if(ch!=' ') {
				map.put(ch, map.getOrDefault(ch, 0)+1);
			}
		}
		
		  List<Character> uniqueChars = new ArrayList<>();
		 
		  
		  
		  for (Map.Entry<Character, Integer> entry : map.entrySet()) {
	            if (entry.getValue() == 1) {
	                uniqueChars.add(entry.getKey());
	            }
	        }
		  
		  System.out.println("unique characters from list : " + uniqueChars); // u, m, e, s, g
		  System.out.println("list size is : " + uniqueChars.size());
		  
		  if(uniqueChars.size()>=2) {
			  System.out.println("second unique character is :"+ uniqueChars.get(1)); // m
		  }

		  
		  System.out.println("last unique character is : " + uniqueChars.get(uniqueChars.size()-1)); //5-1 = 4 ---> g 
	}

}
