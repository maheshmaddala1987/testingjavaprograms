package ArrayPrograms;

public class FindMissingNumberInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1, 2, 3, 5, 6};
		
		int n = a.length+1;
		
		   for (int i = 1; i <= n; i++) {

	            boolean found = false;

	            for (int j = 0; j < a.length; j++) {
	                if (i == a[j]) {
	                    found = true;
	                    break;
	                }
	            }

	            if (found == false) {
	                System.out.println("Missing number: " + i);
	            }
	        }
	}

}
