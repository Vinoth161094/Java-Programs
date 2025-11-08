import java.util.Arrays;

public class ArrayCombinationInt {

	public static void main(String[] args) {
		int[] array1 = { 1, 2, 4, 3, 5 };
		int[] array2 = { 6, 7, 9, 10, 8 };

		int length1 = array1.length;
		int length2 = array2.length;
		
		int[] combinedArray = new int[length1 + length2];

		for (int i = 0; i < length1; i++) {
			combinedArray[i] = array1[i];
		}

		for (int i = 0; i < length2; i++) {
			combinedArray[length1 + i] = array2[i];

		}

		System.out.println("Combined array before sorting: " + Arrays.toString(combinedArray));

		Arrays.sort(combinedArray);

		System.out.println("Combined array after sorting: " + Arrays.toString(combinedArray));

		System.out.println(combinedArray[2]);

//         for (int element : combinedArray) {
//             System.out.println(element);
//         }
//         

//		 int[] combinedArray = new int[array1.length + array2.length];
//		        
//		System.arraycopy(array1, 0, combinedArray, 0, array1.length);
//		        
//System.arraycopy(array2, 0, combinedArray, array1.length, array2.length);
//		        
//		        for (int i : combinedArray) {
//		            System.out.print(i + " ");
//		        }
	}
}
