
public class AmstrangNumber {

	public static void main(String[] args) {

		int num = 153;
		double total = 0;
		int temp = num;
		int len = String.valueOf(num).length();

		while (temp > 0) {
			int digit = temp % 10;
			total = total + Math.pow(digit, len);
			temp = temp / 10;
			

		}
		if (num == total) {
			System.out.println("Armstrong number");

		} else {
			System.out.println(" Not Armstrong number");

		}

	}

}
