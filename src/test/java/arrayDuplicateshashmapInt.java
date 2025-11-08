import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class arrayDuplicateshashmapInt {

	public static void main(String[] args) {
		int[] name = { 1, 2, 3, 4, 5, 1, 2, 3 };

		Map<Integer, Integer> mp = new HashMap<Integer, Integer>();

		for (Integer c : name) {

			if (mp.containsKey(c)) {
				mp.put(c, mp.get(c) + 1);

			} else {

				mp.put(c, 1);

			}
		}

		Set<Entry<Integer, Integer>> cha = mp.entrySet();

		for (Entry<Integer, Integer> ch : cha) {

			if (ch.getValue() > 1) {

				System.out.println("duplicates values are " + ":" + ch.getKey());

			}

		}

	}
}
