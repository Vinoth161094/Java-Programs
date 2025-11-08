import java.util.Arrays;

public class anagram {

    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        // Step 1: Quick length check
        if (s1.length() != s2.length()) {
            System.out.println("Both strings are not anagrams.");
            return; // Stop further execution
        }

        // Step 2: Convert to char arrays
        char[] charArray1 = s1.toCharArray();
        char[] charArray2 = s2.toCharArray();

        // Step 3: Sort both arrays
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);

        // Step 4: Compare sorted arrays
        if (Arrays.equals(charArray1, charArray2)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not an anagram");
        }
    }
}

//String Declarations:
//
//String s1 = "hello";
//String s2 = "hello";
//These are the two strings to be compared to check if they are anagrams.
//Length Check:
//
//The first condition checks if the lengths of s1 and s2 are the same. If they are not, it prints "both strings are not anagram." because strings of different lengths cannot be anagrams.
//Convert Strings to Character Arrays:
//
//The strings s1 and s2 are converted to character arrays chararray1 and chararray2, respectively.
//Sort Character Arrays:
//
//Both character arrays are sorted. Sorting helps in comparing if the two strings have the same characters in the same frequency, but in potentially different orders.
//Compare Sorted Arrays:
//
//The sorted character arrays are compared using Arrays.equals. If they are equal, it prints "anagram"; otherwise, it prints "not an anagram".
//Example Execution:
//For the given strings s1 = "hello" and s2 = "hello":
//
//Both strings have the same length (5).
//When converted to character arrays and sorted, both will result in the array ['e', 'h', 'l', 'l', 'o'].
//Since the sorted arrays are equal, the output will be:
//Conclusion:
//This code correctly identifies if two strings are anagrams by:
//
//Checking their lengths.
//Converting them to character arrays.
//Sorting the character arrays.
//Comparing the sorted arrays for equality.
//If the two strings have the same characters in the same frequency, they will have identical sorted arrays, confirming they are anagrams.
//
//
//





