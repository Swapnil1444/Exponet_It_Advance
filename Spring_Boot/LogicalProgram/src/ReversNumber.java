
public class ReversNumber {

	public static void main(String[] args) {
		
		reversNumber(1234);

	}

	private static void reversNumber(int i) {
		
		while (i>0) {
			int rev=i%10;
			System.out.print(rev);
			i=i/10;
		}
		
	}

}
