
public class SBReplaceCharacters {

	public static void main(String[] args) {
		String input = "tomorrow";
		char targetChar = 'o';
		String[] replacements = { "$$$", "$$", "$" };
		int Count = 0;

		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < input.length(); i++) {
			char Ch = input.charAt(i);
			if (Ch == targetChar && Count < replacements.length) {
				sb.append(replacements[Count]);
				Count++;
			} else {
				sb.append(Ch);
			}
		}

		System.out.println(sb.toString());
	}
}
