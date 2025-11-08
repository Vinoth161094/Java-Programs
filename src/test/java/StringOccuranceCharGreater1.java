import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class StringOccuranceCharGreater1 {

	public static void main(String[] args) {

		String s = "vinothvinothvinuvinuvinua";

		char ss[] = s.toCharArray();

		Map<Character, Integer> mp = new HashMap<Character, Integer>();

		for (char c : ss) {

			if (mp.containsKey(c)) {

				mp.put(c, mp.get(c) + 1);

			} else {

				mp.put(c, 1);

			}

		}
		


		Set<Character> mo = mp.keySet();

		for (char ch : mo) {

			if (mp.get(ch) > 1) {

				System.out.println(ch + ":" + mp.get(ch));

			}
		}
	}
}
