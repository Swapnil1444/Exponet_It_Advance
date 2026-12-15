
public class CheckPalidrom {

	public static void main(String[] args) {

		checkPalidrom(123);
	}

	private static void checkPalidrom(int i) {
		int num=i;
		int rev = 0;
		while (i > 0) {
			int digit = i % 10;
			rev =rev*10+digit;
			i = i / 10;
		}

		System.out.println(rev==num?"Palindrom number":"not Palindrom number");
	}

}
