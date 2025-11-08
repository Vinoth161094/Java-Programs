import java.util.Arrays;

public class SBLCFollowingUC {
	
    public static void main(String[] args) {
    	
    	        String input = "DBacCAbd";
    	        
    	        StringBuilder lowercase = new StringBuilder();
    	        StringBuilder uppercase = new StringBuilder();
    	        
    	      char [] c = input.toCharArray();
    	        for (char ch : c) {
    	            if (Character.isLowerCase(ch)) {
    	                lowercase.append(ch);
    	            } else if (Character.isUpperCase(ch)) {
    	                uppercase.append(ch);
    	            }
    	        }
    	        
    	        // Convert StringBuilder to char array and sort them
    	        char[] lowerArray = lowercase.toString().toCharArray();
    	        char[] upperArray = uppercase.toString().toCharArray();

    	        Arrays.sort(lowerArray);
    	        Arrays.sort(upperArray);

    	        // Merge them by pairing each lowercase with its corresponding uppercase
    	        StringBuilder output = new StringBuilder();
    	        for (int i = 0; i < lowerArray.length; i++) {
    	            output.append(lowerArray[i]).append(upperArray[i]);
    	        }

    	        // Print the final output
    	        System.out.println("Output: " + output.toString());
    	    }
    	
}
