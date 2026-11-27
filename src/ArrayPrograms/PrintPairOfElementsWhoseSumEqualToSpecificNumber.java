package ArrayPrograms;

public class PrintPairOfElementsWhoseSumEqualToSpecificNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {2,3,4,5,6,8,1,7,9};
		
		for(int i=0;i<arr.length;i++) {
			int first = arr[i];
			
			for(int j=i+1;j<arr.length;j++) {
				int second = arr[j];
				
				if(first+second ==9) {
					 System.out.printf("(%d, %d) %n", first, second);
				}
			}
		}

	}

}
