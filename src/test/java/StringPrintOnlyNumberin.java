
public class StringPrintOnlyNumberin {

	public static void main(String[] args) {

		String s = "hello123";

		String ss = "";

		char ch[] = s.toCharArray();

		for (int i = 0; i < ch.length; i++) {

			char c = ch[i];

			if (c >= '0' && c <= '9') {

				ss = ss + c;

			}

		}

		System.out.println(ss);

	}

}
