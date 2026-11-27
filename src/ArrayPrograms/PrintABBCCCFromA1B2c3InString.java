package ArrayPrograms;

public class PrintABBCCCFromA1B2c3InString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String input = "a1b2c3";
	        StringBuilder output = new StringBuilder();

	        for (int i = 0; i < input.length(); i=i+2) {
	            char ch = input.charAt(i);
	            
	            char ch1 = input.charAt(i+1);
	            
	            int count = ch1 - '0';
	            //int count = Character.getNumericValue(input.charAt(i + 1));
	            System.out.println("------------- count ------------- " + count);

	            for (int j = 0; j < count; j++) {
	                output.append(ch);
	            }
	        }

	        System.out.println(output.toString()); // Output: abbccc

	}

}
