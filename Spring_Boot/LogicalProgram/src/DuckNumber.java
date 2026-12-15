
public class DuckNumber {

	public static void main(String[] args) {
		
		
	System.out.println(	checkDuckNo(023)?"is Duck number":"is not Duck Number");

	}

	private static boolean checkDuckNo(int num) {
		
		String snumString=String.valueOf(num);
		for(int i=1;i<snumString.length()-1;i++) {
			if(snumString.charAt(i)=='0') {
				return true;
			}
		}
		return false;
		
	}

}
