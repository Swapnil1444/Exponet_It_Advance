
public class EvenOddNumToSartingAndEnd {

	public static void main(String[] args) {

		printEvenOddNo(2, 20);

	}

	private static void printEvenOddNo(int start, int end) {

		for(int i=start;i<=end;i++) {
			if(i%2==0) {
				System.out.println("Even:"+i);
			}else {
				//System.out.println("Odd:"+i);
			}
		}
		
		for(int i=start;i<=end;i++) {
			if(i%2==0) {
				//System.out.println("Even:"+i);
			}else {
				System.out.println("Odd:"+i);
			}
		}
		
	}

}
