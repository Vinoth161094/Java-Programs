
public class Stringc {

	public static void main(java.lang.String[] args) {

		String s = "I am an Automation Enginner";
		String rev = " ";
		String[] s1 = s.split(" ");
		

		for (String s2 : s1) {
			String s3 = " ";
			for (int i = s2.length() - 1; i >= 0; i--) {
				char c = s2.charAt(i);
				s3 = s3 + c;

			}
			rev = rev + s3 + " ";
		}
		System.out.println(rev);
	}

}
