package infra_questions;

import java.util.*;
/**
 * Group test failures by error message
 */
public class GroupTestFailures {

	public static void main(String[] args) {
		List<String> errors = Arrays.asList(
				"Connection timeout after 10 seconds", 
				"Element not found", 
				"Connection timeout", 
				"HTTP 500",
				"Element not found"
		);
		
		Map<String, Integer> groupByError = new HashMap<>();
		
		for(String error : errors) {
			String err = categorizeError(error);
			groupByError.put(err, groupByError.getOrDefault(err, 0)+1);
		}
		
		for(Map.Entry<String, Integer> entry : groupByError.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
	}
	
	// Helper method that checks for known error patterns and returns standardized category name
	public static String categorizeError(String error) {
	    if (error == null) return "Unknown Error";
	    
	    String lower = error.toLowerCase();

	    if (lower.contains("connection timeout")) {
	        return "Connection Timeout";
	    } else if (lower.contains("element not found")) {
	        return "Element Not Found";
	    } else if (lower.matches(".*http 5\\d{2}.*")) {
	        return "Server Error (5xx)";
	    }
	    return error; // Fallback to original message
	}
}
