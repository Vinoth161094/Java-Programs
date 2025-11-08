
public class SBAlternatecharacterUpperCase {

	public static void main(String[] args) {

		String input = "vinoth";

		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);
			if (i % 2 == 0) {
				sb.append(Character.toUpperCase(ch));
			} else {
				sb.append(ch);
			}
		}

		System.out.println(sb.toString());
	}

}
