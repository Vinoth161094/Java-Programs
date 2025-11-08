
public class findMatchingstringindex {

	public static int findMatchingstringindex(String[] array, String stringtomatch) {

		for (int i = 0; i < array.length; i++) {
			if (array[i].equals(stringtomatch)) {
				return i;
			}

		}
		return -1;

	}

	public static void main(String[] args) {

		String[] arr = { "apple", "grapes", "orange", "banana" };
		String s = "grapes";

		int index = findMatchingstringindex(arr, s);
		System.out.println(index);

	}
}
