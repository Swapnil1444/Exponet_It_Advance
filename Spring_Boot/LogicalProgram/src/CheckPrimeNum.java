
public class CheckPrimeNum {

	public static void main(String[] args) {

		System.out.println(checkPrime(5));

	}

	private static boolean checkPrime(int num) {

		if (num <= 1) {
			return false;
		}

		for (int i = 2; i <= Math.sqrt(num); i++) {
			if (num % i == 0) {
				return false;
			}
		}

		return true;
	}

}
