package ArrayPrograms;

public class MissingNumberFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		   int arr[]= {1,2,3,5,6,7,8};    
		  
		
		   // Total count of numbers including the missing one
	        int n = arr.length + 1; // 7+1 =8
	        
	        // Calculate the expected sum of 1 to n
	        int expectedSum = n * (n + 1) / 2;   // 8*9=72 --> 72/2=36
	        System.out.println("expected sum is : " + expectedSum);
	        
	        
	        
	        // Calculate the actual sum using a for loop
	        int actualSum = 0;
	        for (int i = 0; i < arr.length; i++) {
	            actualSum = actualSum  + arr[i];
	        }
	        
	        System.out.println("Actual sum is : " + actualSum);
	        
	        int missingNumber = expectedSum - actualSum;
	        System.out.println("Missing number is: " + missingNumber);

	}

}
