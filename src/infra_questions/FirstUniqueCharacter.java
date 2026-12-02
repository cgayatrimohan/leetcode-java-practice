package infra_questions;

import java.util.*;

public class FirstUniqueCharacter {

	public static void main(String[] args) {
		List<String> runs = new ArrayList<>();
		runs.add("create");
		runs.add("delete");
		runs.add("delete");
		
		System.out.println(firstUniq(runs));

	}
	
	private static String firstUniq(List<String> runs) {
		
		Map<String, Integer> map = new LinkedHashMap<>();
		
		for(String c : runs) {
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		
		for(Map.Entry<String, Integer> entry : map.entrySet()) {
			if(entry.getValue() == 1) {
				return entry.getKey();
			}
		}
		return null;
	}

}
