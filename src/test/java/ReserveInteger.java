
public class ReserveInteger {

	public static void main(String[] args) {
		int a = 123;
		int rev = 0;
		while (a != 0) {
			rev = rev * 10 + a % 10;
			System.out.println(rev);

			a = a / 10;
			System.out.println(a);


		}
		System.out.println(rev);

	}

}
