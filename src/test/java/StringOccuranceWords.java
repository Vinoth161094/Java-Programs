import java.util.HashMap;
import java.util.Map;

public class StringOccuranceWords {

	public static void main(String[] args) {

		String s = "vinoth is vinoth is the new";

		String ss[] = s.split(" ");

		Map<String, Integer> mp = new HashMap<String, Integer>();

		for (String c : ss) {

			if (mp.containsKey(c)) {

				mp.put(c, mp.get(c) + 1);

			} else {

				mp.put(c, 1);

			}

		}

		System.out.println(mp);

	}

}
