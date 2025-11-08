import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class arrayDuplicateshashmapString {

	public static void main(String[] args) {

		String s[] = { "vinoth", "vinoth", "anand", "saravanan", "anand" };

		Map<String, Integer> mp = new HashMap<String, Integer>();

		for (String c : s) {

			if (mp.containsKey(c)) {
				mp.put(c, mp.get(c) + 1);

			} else {

				mp.put(c, 1);

			}
		}

		Set<Entry<String, Integer>> cha = mp.entrySet();

		for (Entry<String, Integer> ch : cha) {

			if (ch.getValue() > 1) {

				System.out.println("duplicates values are " + ":" + ch.getKey());

			}
		}
	}

}
