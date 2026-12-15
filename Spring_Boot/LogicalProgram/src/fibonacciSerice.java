
public class fibonacciSerice {

	public static void main(String[] args) {

		fibonacciSericeNum(10);

	}

	private static void fibonacciSericeNum(int num) {

		int a = 0, b = 1;
		for (int i = 1; i <= num; i++) {
			System.out.println(" " + a);
			int next = a + b;
			a = b;
			b = next;
		}

	}

}
