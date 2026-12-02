package infra_questions;

import java.util.Arrays;
/**
 * 238. Product of Array Except Self
 */
public class ProductOfArrayExceptSelf {

	public static void main(String[] args) {
		int[] nums = {1,2,3,4};
		System.out.println(Arrays.toString(productArray(nums)));
	}

	private static int[] productArray(int[] nums) {
		int length = nums.length;
		
		// Final answer array to be returned
		int[] answer = new int[length];
		
		// answer[i] contains the product of all the elements to the left
        // Note: for the element at index '0', there are no elements to the left,
        // so the result[0] would be 1
		answer[0] = 1;
		
		for(int i = 1; i < nums.length; i++) {
			// answer[i - 1] already contains the product of elements to the left of 'i - 1'
            // Simply multiplying it with nums[i - 1] would give the product of all
            // elements to the left of index 'i'
			answer[i] = nums[i-1] * answer[i-1];
		}
		
		// right contains the product of all the elements to the right
        // Note: for the element at index 'length - 1', there are no elements to the right,
        // so the right would be 1
		int right = 1;
		

		for(int i = nums.length - 1; i >= 0; i--) {
			// For the index 'i', Right would contain the
            // product of all elements to the right. We update Right accordingly
			answer[i] = answer[i] * right;
			right *= nums[i];
		}
		return answer;
	}
}
