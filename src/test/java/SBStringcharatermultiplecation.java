
public class SBStringcharatermultiplecation {

	public static String repeatChar(char c, int n) {

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < n; i++) {
			sb.append(c);
		}
	//	System.out.println(sb.toString());
		 return sb.toString();

	}

	public static void main(String[] args) {

		String s = "vinoth";

		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);

			sb.append(repeatChar(c, i + 1));
		}

		System.out.println(sb.toString());
	}

}
