package javaexamples;

import java.util.LinkedHashMap;
import java.util.Map;

public class NonRepeatedCharacter {

    public static void main(String[] args) {

        String s = "maheshreddy";

        int nonRepeatedCount = 0;
        char secondNonRepeated = '\0';
        char lastNonRepeated = '\0';

        for (int i = 0; i < s.length(); i++) {

            int count = 0;

            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    count++;
                }
            }

            if (count == 1) {
                nonRepeatedCount++;

                if (nonRepeatedCount == 2) {
                    secondNonRepeated = s.charAt(i);
                }

                lastNonRepeated = s.charAt(i);
            }
        }

        System.out.println("2nd Non-Repeated Character : " + secondNonRepeated);
        System.out.println("Last Non-Repeated Character: " + lastNonRepeated);
        
        System.out.println("======================= second approach ===============================");
        
        
        
        String str = "prasanthreddy";
        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int nonRepeatedCountt = 0;
        Character second = null;
        Character last = null;

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() >1) {
                nonRepeatedCountt++;

                if (nonRepeatedCount == 1) {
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