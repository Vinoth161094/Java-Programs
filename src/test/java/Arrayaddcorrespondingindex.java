import java.util.Arrays;

public class Arrayaddcorrespondingindex {

	public static void main(String[] args) {
		
		int[] array1 = { 1, 2, 3, 4, 5 };
		int[] array2 = { 6, 7, 8, 9, 10 };
		
		int length1 = array1.length;
		int length2 = array2.length;

		int[] sumArray = new int[length1];

		if (length1 != length2) {
			System.out.println("Arrays must be of the same length to add.");
		}

		for (int i = 0; i <length1; i++) {
			sumArray[i] = array1[i] + array2[i];
		}
		System.out.println("add the corresponding array " + Arrays.toString(sumArray));

	}

}
//array1 and array2 are two integer arrays with the same length.
//sumArray is an integer array initialized with the same length as array1 (and array2). This array will store the sum of corresponding elements from array1 and array2.
//This condition checks if array1 and array2 have the same length. If they don't, it prints an error message and exits the program using return.
//This loop iterates over the elements of array1 and array2, adding the corresponding elements and storing the result in sumArray.
//This line prints the sumArray which contains the sums of the corresponding elements from array1 and array2.
