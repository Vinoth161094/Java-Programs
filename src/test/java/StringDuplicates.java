import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class StringDuplicates {

	public static void main(String[] args) {

		String s = "aaaabccccdeeo";
		String s1 = "";

		char ss[] = s.toCharArray();

		Map<Character, Integer> mp = new HashMap<Character, Integer>();

		for (char c : ss) {

			if (mp.containsKey(c)) {
				mp.put(c, mp.get(c) + 1);

			} else {

				mp.put(c, 1);
			}
		}

		Set<Entry<Character, Integer>> cha = mp.entrySet();

		for (Entry<Character, Integer> ch : cha) {

			if (ch.getValue() > 1) {
				s1 = s1 + ch.getKey();

			}
		}
		System.out.println("Duplicates value : " + s1);

	}
}