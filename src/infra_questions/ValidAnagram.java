package infra_questions;

import java.util.*;

public class ValidAnagram {

	public static void main(String[] args) {
		String s = "listen";
		String t = "silent";
		
		System.out.println(isAnagram(s, t));

	}

	private static boolean isAnagram(String s, String t) {
		if(s.length() != t.length()) return false;
		
		Map<Character, Integer> map = new HashMap<>();
		
		for(int i = 0; i < s.length(); i++) {
			map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
			map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) - 1);
		}
		
		for(char c : map.keySet()) {
			if(map.get(c) != 0) {
				return false;
			}
		}
		return true;
	}
}
