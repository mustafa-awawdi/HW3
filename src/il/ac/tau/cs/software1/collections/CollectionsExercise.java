package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> resultMap = new HashMap<>();

	for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				Set<String> valueSet = entry.getValue();

				if (!resultMap.containsKey(key)) {
					resultMap.put(key, new HashMap<>());
				}
				Map<String, Integer> stringCounts = resultMap.get(key);

				for (String s : valueSet) {
					if (stringCounts.containsKey(s)) {
						stringCounts.put(s, stringCounts.get(s) + 1);
					} else {
						stringCounts.put(s, 1);
					}
				}
			}
		}

	Map<Character, Integer> result = new HashMap<>();
	for (Map.Entry<Character, Map<String, Integer>> entry : resultMap.entrySet()) {
		int maxCount = 0;
		for (int count : entry.getValue().values()) {
			if (count > maxCount) {
				maxCount = count;
			}
		}
		result.put(entry.getKey(), maxCount);
	}

    return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		
	List<Integer> result = new ArrayList<>(lst);

    Collections.sort(result, new Comparator<Integer>() {
        @Override
        public int compare(Integer a, Integer b) {
            return Double.compare(Math.cos(a % p), Math.cos(b % p));
        }
    });

    return result;
	}
}
