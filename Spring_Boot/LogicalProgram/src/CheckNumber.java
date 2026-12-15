
public class CheckNumber {

	public static void main(String[] args) {

		System.out.println(CheckNumber(-1));

	}

	public static String CheckNumber(int num) {
		if (num == 0) {
			return "Zero";
		} else if (num > 0) {
			return "Psitive";
		} else {
			return "Negative";
		}

	}

}
