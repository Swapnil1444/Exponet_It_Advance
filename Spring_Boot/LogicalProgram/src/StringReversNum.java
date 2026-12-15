
public class StringReversNum {

	public static void main(String[] args) {
		
		
		int num= 100;
		reversNumber(String.valueOf(num));
	}

	private static void reversNumber(String string) {
		
		StringBuilder builder=new StringBuilder();
		for(int i=string.length()-1;i>=0;i--) {
		   builder.append(string.charAt(i));	
		}
		System.out.println(builder);
	}

}
