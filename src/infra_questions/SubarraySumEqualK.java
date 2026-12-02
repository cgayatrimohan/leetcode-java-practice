package infra_questions;

import java.util.*;

public class SubarraySumEqualK {

	public static void main(String[] args) {
		int[] nums = {2,1,1,-1,1,3,4,2,3};
		int k = 8;
		
		System.out.println(subarraySum(nums, k));
		
	}
	
	private static int subarraySum(int[] nums, int k) {
		int ans = 0;
		int curr = 0;
		
		Map<Integer, Integer> counts = new HashMap<>();
		counts.put(0, 1); // empty prefix -> to count valid subarrays that start right at index 0
		
		for(int i = 0; i < nums.length; i++) {
			curr += nums[i];
			
			if(counts.containsKey(curr - k)) {
				ans += counts.getOrDefault(curr-k, 0);
			}
			counts.put(curr-k, counts.getOrDefault(curr - k, 0) + 1);
		}

		return ans;	
	}
}
