package infra_questions;

import java.util.Arrays;

/**
 * LC - 14
 */
public class CommonPathPrefixFailingTest {

	public static void main(String[] args) {
		String[] strs = { "flower", "flow", "flight"};
		System.out.println(longestCommonPrefixII(strs));
	}

	/** 
	 * Requires sorting
	 * @param strs
	 * @return
	 */
	@SuppressWarnings("unused")
	private static String longestCommonPrefix(String[] strs) {
		if (strs == null || strs.length == 0)
			return "";

		Arrays.sort(strs);

		String left = strs[0];
		String right = strs[strs.length - 1];
		int index = 0;

		while (index < left.length() && index < right.length()) {
			if (left.charAt(index) == right.charAt(index)) {
				index++;
			} else {
				break;
			}
		}

		return left.substring(0, index);
	}

	/** 
	 * Horizontal Scanning
	 * 
	 * @param strs
	 * @return string
	 */
	public static String longestCommonPrefixII(String[] strs) {
		if (strs.length == 0) return "";
		
		// Start by assuming the first string is the entire common prefix
		String prefix = strs[0];
		
		// Loop through the rest of the strings in the array
		for (int i = 1; i < strs.length; i++)
			// Keep trimming the last character of prefix until strs[i] starts with it
			while (strs[i].indexOf(prefix) != 0) {
				prefix = prefix.substring(0, prefix.length() - 1);
				
	            // Early exit: if nothing is left, there is no common prefix
				if (prefix.isEmpty()) return "";
			}
		return prefix;
	}
}
