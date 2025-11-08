
public class StringNumberAdd {

	public static void main(String[] args) {
		String s = "vinot7h11vi2ny106";

		int sum = 0;

		char[] array = s.toCharArray();

		for (char c : array) {
			if (Character.isDigit(c)) {
				sum = sum + Integer.parseInt(String.valueOf(c));
			}
		}
		System.out.println(sum);

	}

}
