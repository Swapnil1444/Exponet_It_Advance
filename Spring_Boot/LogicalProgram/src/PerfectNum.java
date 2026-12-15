
public class PerfectNum {

	public static void main(String[] args) {

		checkPerfectNum(496);

	}

	private static void checkPerfectNum(int num) {

		int total = 0;
		for (int i = 1; i < num; i++) {
			if (num % i == 0) {
				total = total + i;
			}
		}
		System.out.println(total == num ? "Perfect Num" : "No Perfect Num");

	}

}
