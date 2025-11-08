import java.util.HashSet;
import java.util.Set;

public class arrayduplicateshashset {

	public static void main(String[] args) {
		int[] name = { 1, 2, 3, 4, 5, 1, 2, 3 };

		Set<Integer> charmap = new HashSet<Integer>();
		for (int e : name) {
			if (charmap.add(e) == false) {
				System.out.println("duplicates values are " + e);

			}

		}

	}
}
