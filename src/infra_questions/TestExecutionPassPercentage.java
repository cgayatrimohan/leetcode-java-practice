package infra_questions;

import java.util.*;
/**
 * Calculate test execution pass percentage
 */
public class TestExecutionPassPercentage {

	public static void main(String[] args) {
		
		List<String> results = Arrays.asList("PASS", "FAIL", "PASS", "FAIL", "PASS", "SKIPPED");
		
		System.out.println("Total: " + results.size());
		
		Map<String, Integer> map = new HashMap<>();
		
		for(String result: results) {
			map.put(result, map.getOrDefault(result, 0) + 1);
		}
		
		int passPercentage = 0;
		
		for(Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
			if(entry.getKey().equals("PASS")) {
				passPercentage(entry.getValue(), results.size());
			}
		}
		
		System.out.println("Pass Percentage = " + passPercentage + "%");
	}
	
	private static double passPercentage(int passedTests, int total) {
		return (passedTests * 100) / total;
	}
}
