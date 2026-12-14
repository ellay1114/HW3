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
        Map<CharWithStr, Integer> charCount = new HashMap<>();
        Map<Character, Integer> result = new HashMap<>();

        // Count the strings appearences
        for (Map<Character, Set<String>> map : mapsList) {
            for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
                Character c = entry.getKey();

                // Make sure all of the characters are in the result
                result.putIfAbsent(c, 0);

                for (String s : entry.getValue()) {
                    CharWithStr key = new CharWithStr(c, s);
                    count(charCount, key);

                    // Update the char count
                    if (charCount.get(key) > result.get(c)) {
                        result.put(c, charCount.get(key));
                    }
                }
            }
        }

        return result;
    }

    private static void count(Map<CharWithStr, Integer> charCount, CharWithStr chr) {
        charCount.put(chr, charCount.getOrDefault(chr, 0) + 1);
    }

    private record CharWithStr(Character chr, String str) {}

    /*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
     */
    public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
        List<Integer> sortedLst = new ArrayList<>(lst);
        Collections.sort(sortedLst, new WeirdComparator(p));
        return sortedLst;
    }

    private static class WeirdComparator implements Comparator<Integer> {

        private int p;

        public WeirdComparator(int p) {
            this.p = p;
        }

        @Override
        public int compare(Integer num1, Integer num2) {
            // Returns negative if num1 < num2, zero if equal, else positive
            return Double.compare(Math.cos(num1 % p), Math.cos(num2 % p));
        }

    }
}
