package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String,Integer>> helpMap = new HashMap<>();

		for(Map<Character, Set<String>> map : mapsList){
			for(Character c : map.keySet()){
				helpMap.putIfAbsent(c, new HashMap<>());
				Map<String, Integer> insideHelpMap = helpMap.get(c);

				for(String s : map.get(c)){
					if (insideHelpMap.containsKey(s)){
						insideHelpMap.put(s, insideHelpMap.get(s)+1);
					}
					else{
						insideHelpMap.put(s, 1);
					}
				}
			}
		}

		Map<Character, Integer> ans = new HashMap<>();
		for(Character c : helpMap.keySet()){
			int max = 0;
			for(String s: helpMap.get(c).keySet()){
				if(helpMap.get(c).get(s) > max){
					max = helpMap.get(c).get(s);
				}
			}
			ans.put(c, max);

		}
		return ans;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */

	private static class WeirdComparator implements Comparator<Integer> {
		private int p;

		public WeirdComparator(int p){
			this.p = p;
		}

		@Override 
		public int compare(Integer a, Integer b){
			return Double.compare(Math.cos(a % p), Math.cos(b % p));
		}
	}

	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> ans = new ArrayList<>(lst);
		Collections.sort(ans, new WeirdComparator(p));
		return ans;
	}
}
