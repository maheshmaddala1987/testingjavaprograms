package ArrayPrograms;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.IntStream;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int arr[]= {2,4,7,1,9,5};
		
		int left = 0;
		int right = arr.length-1;
		
		while(left<right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right]= temp;
			left++;
			right--;
			
		}
		
		System.out.println(Arrays.toString(arr));
		
		
		  int[] reversed = IntStream.range(0, arr.length)
                  .map(i -> arr[arr.length - 1 - i])
                  .toArray();
                  
          System.out.println(Arrays.toString(reversed));
		
		Collections.reverse(Arrays.asList(arr));
	    System.out.println(Arrays.toString(arr)); 

	}

}
