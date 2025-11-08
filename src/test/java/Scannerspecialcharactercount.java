import java.util.Scanner;

public class Scannerspecialcharactercount {

	public static void main(String[] args) {
		
		String s = "@%^ghyijj45^";
		
//		        Scanner s = new Scanner(System.in);
//		        String textInput = s.nextLine();
//		        s.close();

		        int charCount = 0;		
		        char[] array = s.toCharArray();

				for (char c : array) {

		     //   or
		       //for (int i = 0; i < s.length(); i++) {
//		            char ch = s.charAt(i);
		            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
		            	charCount++;
		            }

		        }
		        System.out.println(charCount);
	            }
}
		
