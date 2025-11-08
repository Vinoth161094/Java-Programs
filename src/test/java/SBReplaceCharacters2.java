
public class SBReplaceCharacters2 {

	public static void main(String[] args) {
		String input = "helloworld";
		char targetChar = 'l';
		char[] replacements = { '1', '2', '3' };
		int Count = 0;
		StringBuilder sb = new StringBuilder(input);

		for (int i = 0; i < input.length(); i++) {
			char Ch = input.charAt(i);

			if (Ch == targetChar && Count < replacements.length) {
				sb.setCharAt(i, replacements[Count]);
				Count++;
			}
		}

		System.out.println(sb.toString());
	}
}
