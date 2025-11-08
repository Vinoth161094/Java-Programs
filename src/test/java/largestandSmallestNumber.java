
public class largestandSmallestNumber {

	public static void main(String[] args) {

		int[] arr = { 100, 300, 799, 1000, 56,1 };

		int largest = arr[0];
		int smallest = arr[0];

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > largest) {
				largest = arr[i];

			} else if (arr[i] < smallest) {
				smallest = arr[i];

			}
		}

		System.out.println("Largest Number is " + largest);
		System.out.println("Smallest Number is " + smallest);

	}

}
