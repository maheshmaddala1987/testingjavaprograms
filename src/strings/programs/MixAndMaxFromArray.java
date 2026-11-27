package strings.programs;

public class MixAndMaxFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int[] numbers = {8, 3, 6, 1, 9};

	        // Initialize min and max with the first element
	        int min = numbers[0];
	        int max = numbers[0];

	        // Loop through the array to compare elements
	        for (int i = 1; i < numbers.length; i++) {
	            if (numbers[i] < min) {
	                min = numbers[i];
	            }
	            if (numbers[i] > max) {
	                max = numbers[i];
	            }
	        }

	        System.out.println("Minimum: " + min);
	        System.out.println("Maximum: " + max);

	}

}
