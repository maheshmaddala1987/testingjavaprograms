package javaexamples;

import java.util.Arrays;

public class KeepZeroFirstAndValuesecondInTheArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int[] a = {1, 0, 8, 1, 0, 6, 3, 0};
	        int writeIndex = a.length - 1;
	        
	        System.out.println(writeIndex);

	        // Move non-zero numbers to the end, starting from the right
	        for (int i = a.length - 1; i >= 0; i--) {
	            if (a[i] != 0) {
	                a[writeIndex] = a[i];
	                writeIndex--;
	            }
	        }
	        
	        System.out.println(writeIndex);

	        // Fill the remaining positions at the front with zeros
	        while (writeIndex >= 0) {
	            a[writeIndex] = 0;
	            writeIndex--;
	        }
	        
	   

	        System.out.println(Arrays.toString(a));
	        
	}

}
