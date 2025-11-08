import java.util.*;
import java.util.HashMap;
import java.util.Map;

public class StringOccuranceWordsGreater1 {

	public static void main(String[] args) {
		String s = "vinoth vinoth vinu vinu vinu balaji";

		String ss[] = s.split(" ");

		Map<String, Integer> mp = new HashMap<String, Integer>();

		for (String c : ss) {

			if (mp.containsKey(c)) {

				mp.put(c, mp.get(c) + 1);

			} else {

				mp.put(c, 1);

			}

		}

		Set<String> mo = mp.keySet();

		for (String ch : mo) {

			if (mp.get(ch) > 1) {

				System.out.println(ch + ":" + mp.get(ch));

			}
		}
	}
}
