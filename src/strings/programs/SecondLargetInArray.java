package strings.programs;

import java.util.Arrays;
import java.util.Comparator;

public class SecondLargetInArray {
    public static int getSecondLargest(int[] arr) {
        // Return -1 if array doesn't have at least two elements
        if (arr == null || arr.length < 2) {
            return -1; 
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        
       

        for (int num : arr) {
            // Case 1: Current number is greater than the largest found so far
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } 
            // Case 2: Current number is between largest and second largest (ignoring duplicates)
            else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        // If secondLargest was never updated, a distinct second largest doesn't exist
       // return (secondLargest == Integer.MIN_VALUE) ? -1 : secondLargest;
        
        return secondLargest;
    }

    public static void main(String[] args) {
        int[] numbers = {12, 35, 1, 10, 34, 35};
        System.out.println("Second Largest: " + getSecondLargest(numbers)); // Outputs 34
        
        
        
        
        
        
        
        
        
        
        int[] numberss = {12, 35, 1, 10, 34, 35};

        int secondLargest = Arrays.stream(numberss)
                .boxed()                              // Box primitive int to Integer
                .distinct()                           // Remove duplicates
                .sorted(Comparator.reverseOrder())    // Sort in descending order
                .skip(1)                              // Skip the highest number
                .findFirst()                          // Grab the next highest number
                .orElse(-1);                          // Return -1 if it doesn't exist

        System.out.println("Second Largest: " + secondLargest); // Outputs 34
    }
}

