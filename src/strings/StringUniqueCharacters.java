package strings;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class StringUniqueCharacters {

    public static void main(String[] args) {
        String ss = "testingby";

        for (int i = 0; i < ss.length(); i++) {
            boolean isUnique = true; // assume current char is unique

            for (int j = 0; j < ss.length(); j++) {
                if (i != j && ss.charAt(i) == ss.charAt(j)) {
                    isUnique = false; // found a duplicate
                    break;
                }
            }

            if (isUnique) {
                System.out.println("Non-repeated character: " + ss.charAt(i));
            }
        }
        
        
        
        //2 - Approach using set interface
        String input = "programming";
        
        Set<Character> set = new LinkedHashSet<>();
        
        for(char ch : input.toCharArray()) {
        	set.add(ch);
        }
        
        //read the unique characters from set
        
        for(char ch : set) {
        	System.out.println(ch);
        }
        
        System.out.println(" 3 - Approach ---- Characters occurring exactly once: ");
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            
            // If first occurrence index matches the last occurrence index, it is strictly unique
            if (input.indexOf(ch) == input.lastIndexOf(ch)) {
                System.out.print(ch);
            }
        }
    }
}
