package strings.programs;

import java.util.*;

public class UniqueCharactersFromString {
	public static void main(String[] args) {
		System.out.println("Enter input: ");
		Scanner input = new Scanner(System.in);
		String s = input.next();
		input.close();

		LinkedHashMap<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		for (Character c : s.toCharArray()) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}
		
		// Unique characters from String
		for (Map.Entry e : map.entrySet()) {
			if ((int) e.getValue() ==1)
				System.out.println(e.getKey());
		}
		
		//Duplicate characters from string
		for (Map.Entry e : map.entrySet()) {
			if ((int) e.getValue() >1)
				System.out.println(e.getKey());
		}
		
		
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
		    System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
		}
		
	}
}
