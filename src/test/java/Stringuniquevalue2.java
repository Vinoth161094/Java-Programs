import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Stringuniquevalue2 {

	public static void main(String[] args) {

		        String inputString = "vinothvin";
		        StringBuilder resultString = new StringBuilder();

		        for (int i = 0; i < inputString.length(); i++) {
		            char currentChar = inputString.charAt(i);
		            if (inputString.indexOf(currentChar) == inputString.lastIndexOf(currentChar)) {
		                resultString.append(currentChar);
		            }
		        }

		        System.out.println("String after removing duplicates: " + resultString.toString());
		    }
		
	
}