
public class StringReverseparticularword {

	public static void main(String[] args) {
		String s = "India is my best country";
		String s1 = "best";
		String rev = " ";
		String[] words = s.split(" ");

		for (String s4 : words) {
			String s5 = "";
			if (s4.equals(s1))
				for (int i = s4.length() - 1; i >= 0; i--) {
					char c = s4.charAt(i);
					s5 = s5 + c;

				}
			rev = rev + s5;

		}

		System.out.println(rev);

	}
}
