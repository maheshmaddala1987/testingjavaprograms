package ArrayPrograms;

public class PrintA1B2c3FromABBCCCInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s ="abbccc";
		StringBuilder sb = new StringBuilder();
		
		int count =1;
		
		for(int i=0;i<s.length();i++) {
			
			if(i+1<s.length() && s.charAt(i)==s.charAt(i+1)) {
				count++;
			}
			else {
				sb.append(s.charAt(i)).append(count);
				count=1;
			}
		}
		
		System.out.println(sb.toString());

	}

}
