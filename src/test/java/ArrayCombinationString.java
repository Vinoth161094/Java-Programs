import java.util.Arrays;

public class ArrayCombinationString {

	public static void main(String[] args) {
		String[] array1 = { "apple", "banana", "cherry" };
		String[] array2 = { "grape", "fig", "elderberry", "date" };

		int length1 = array1.length;
		int length2 = array2.length;

		String[] combinedArray = new String[length1 + length2];

		for (int i = 0; i < length1; i++) {
			combinedArray[i] = array1[i];
		}

		for (int i = 0; i < length2; i++) {
			combinedArray[length1 + i] = array2[i];
		}
		System.out.println("Combined array before sorting: " + Arrays.toString(combinedArray));

		Arrays.sort(combinedArray);

		System.out.println("Combined array after sorting: " + Arrays.toString(combinedArray));

		System.out.println(combinedArray[4]);

//	            for (String element : combinedArray) {
//	                System.out.println(element);
//	            }
	}
}

//	        String[] s1 = {"Tenzin", "Jasleen", "Kimaya", "Atharv"};
//	        String[] s2 = {"Ishaan", "Anju", "Indu", "Jai", "Neesha"};
//	        
//	        String[] combinedArray = new String[s1.length + s2.length];
//	        
//	        System.arraycopy(s1, 0, combinedArray, 0, s1.length);
//	        
//	        System.arraycopy(s2, 0, combinedArray, s1.length, s2.length);
//	        
//	        for (String str : combinedArray) {
//	            System.out.print(str + " ");
//	        }
