package ArrayPrograms;

public class DuplicateElementsFromArray {

	 public static void main(String[] args) {
		    //Initializing an int array
		    int [] numbers = new int [] {2, 4, 6, 8, 4, 6, 10, 10};
		    System.out.println("Duplicate elements in given array are: ");
		    //Comparing each element of the array with all other elements
		    for(int i = 0; i < numbers.length; i++) {
		      for(int j = i + 1; j < numbers.length; j++) {
		        if(numbers[i] == numbers[j]) {
		          //printing duplicate elements
		          System.out.println(numbers[j]);
		        }
		      }
		    }
		    
		    
		    
		    String [] names = new String [] {"Tom", "Steve", "Rick", "Steve", "Rick"};
		    System.out.println("Duplicate elements in the given array: ");
		    //Comparing each element of the array with all other elements
		    for(int i = 0; i < names.length; i++) {
		      for(int j = i + 1; j < names.length; j++) {
		        if(names[i].equals(names[j])){
		          //printing duplicate elements
		          System.out.println(names[j]);
		        }
		      }
		    }
		    
		    
		    
		    
		    
		    
		    
		    
		  }
		}