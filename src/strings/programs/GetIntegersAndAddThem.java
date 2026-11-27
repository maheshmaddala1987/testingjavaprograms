package strings.programs;

public class GetIntegersAndAddThem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s ="abc@#5478&";
		
		int count = 0;
		
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			
			if(Character.isDigit(ch)) {
				//count = count + Character.getNumericValue(ch);
				count = count + Integer.parseInt(String.valueOf(ch)); 
				
			}
		}
		
		System.out.println(count);

	}

}
