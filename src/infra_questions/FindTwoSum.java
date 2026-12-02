package infra_questions;

import java.util.*;

public class FindTwoSum {

	public static void main(String[] args) {
		int[] nums = {2, 7, 11, 15};
		int target = 9;
		System.out.println(Arrays.toString(twoSum(nums, target)));

	}

	private static int[] twoSum(int[] nums, int target) {
		if(nums == null || nums.length < 2) return nums;
		
		Map<Integer, Integer> map = new HashMap<>();
		
		for(int i = 0; i < nums.length; i++) {
			int seen = target - nums[i];
			
			if(map.containsKey(seen)) {
				return new int[] {map.get(seen), i};
			}
			map.put(nums[i], i);
		}
		return new int[] {};
	}
}
