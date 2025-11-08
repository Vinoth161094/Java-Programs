import java.util.*;
import java.util.Map.Entry;

public class HashMapp {

	public static void main(String[] args) {

		Map<String, Integer> hmap = new HashMap<String, Integer>();

		hmap.put("Vinoth", 1);
		hmap.put("vivek", 2);
		hmap.put("balaji", 3);
		hmap.put("arun", 4);

		Set<Entry<String, Integer>> entrys = hmap.entrySet();

		for (Entry<String, Integer> entry : entrys) {

			System.out.println("the key are: " + entry.getKey() + " the value are: " + entry.getValue());
		}

	}

}
