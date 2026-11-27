package javaexamples;

public class MissingNumber {

    public static void main(String[] args) {

        int[] arr = {1, 3, 4, 5};
        int n = 5;
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        System.out.println("Missing Number: " + (n * (n + 1) / 2 - sum));
        
        System.out.println("==================== second Approach =============================");
        
        int[] a = {1, 2, 3, 4, 6};
        int m = a.length + 1;

        for (int j = 1; j <= m; j++) {
            boolean found = false;

            for (int number : a) {
                if (number == j) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Missing number is " + j);
                break;
            }
        }
        
        
        
        
        
        
        
        
        
        
    }
}