package ArrayPrograms;

import java.util.Scanner;

public class SecondLargestAndSmallestElmentsFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
        
        int arr[]= {2,3,6,1,9,8,4,5};   //Declare array 
     
    
              
       for(int i=0;i<arr.length;i++)     //Use to hold the element
       {
           for(int j=i+1;j<arr.length;j++)    //Use to compare with the rest of the elements 
           {
               if(arr[i]<arr[j])     //Check and swap
               {
                   int temp=arr[i];
                   arr[i]=arr[j];
                   arr[j]=temp;
               }
           }
       }
       
       System.out.println("Second Largest element is "+arr[1]);   //Display second largest element.
       System.out.println("Second Smallest element is "+arr[arr.length-2]);  //Display second smallest element.
   }

}
