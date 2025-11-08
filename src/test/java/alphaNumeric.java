import java.util.regex.Pattern;

public class alphaNumeric {

	public static void main(String[] args) {
		String rex = "[a-z]+[0-9]";
		String s = "vinoth1";

		boolean matches = Pattern.matches(rex, s);
		System.out.println(matches);

	}

}
//String rex = "[A-Z][a-z]+[0-9]";
