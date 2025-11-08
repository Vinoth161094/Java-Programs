public class SecondLargestNumber {

	public static void main(String[] args) {

		int arr[] = { 10, 20, 30, 40, 500,100 };
		int largest = arr[0];
		int Secondary_largest = arr[0];

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				Secondary_largest = largest;

				largest = arr[i];

				
			}

			else if (arr[i] > Secondary_largest && arr[i] != largest) {
				Secondary_largest = arr[i];
			}

		}
		System.out.println("largest number " + largest);
		System.out.println("Secondary_largest number " + Secondary_largest);

	}

}
