import java.util.Arrays;

public class AscendingOrderArray {

	public static void main(String[] args) {

		int[] arr = { 100, 300, 799, 1000, 56 };

		int temp;

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] > arr[j]) {
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}

			}
			System.out.println(arr[i]);
		}

		System.out.println("Sorted array using nested loops: " + Arrays.toString(arr));

		Arrays.sort(arr);
		System.out.println("Sorted array using Arrays.sort(): " + Arrays.toString(arr));

	}

}
