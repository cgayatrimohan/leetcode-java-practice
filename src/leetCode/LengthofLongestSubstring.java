package leetCode;

import java.util.*;
/**
 * 3. Longest Substring Without Repeating Characters
 */
public class LengthofLongestSubstring {

	public static void main(String[] args) {
		String s = "abcabcbb";
		System.out.println(findLength(s));

	}

	/**
	 * Sliding window approach
	 */
	public static int findLength(String s) {
		Map<Character, Integer> map = new HashMap<>();
		int left = 0;
		int maxLen = 0;
		
		for(int right = 0; right < s.length() - 1; right++) {
			char c = s.charAt(right);
			
			 // If character seen before, move 'left' pointer
			if(map.containsKey(c)) {
				left = Math.max(left, map.get(c) + 1);
			}
			// Store/update the latest index of the character
			map.put(c, right);
			
			// Calculate max length
			maxLen = Math.max(maxLen, right - left + 1);
		}
		return maxLen;
	}
}
