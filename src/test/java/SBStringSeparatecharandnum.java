
public class SBStringSeparatecharandnum {

	public static void main(String[] args) {

		String s = "abc123abcd";
		
		StringBuilder numbers = new StringBuilder();
		StringBuilder characters = new StringBuilder();

		char[] cc = s.toCharArray();

		for (char c : cc) {
			if (Character.isDigit(c)) {
				numbers.append(c);
			} else if (Character.isLetter(c)) {
				characters.append(c);
			}
		}

		System.out.println("Characters: " + characters.toString());
		System.out.println("Numbers: " + numbers.toString());
	}

}
