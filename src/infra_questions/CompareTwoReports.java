package infra_questions;

import java.util.*;
/**
 * Compare two test execution reports
 * Identify newly failing tests compared with the previous execution.
 */
public class CompareTwoReports {

	public static void main(String[] args) {
		Map<String, String> previous = new HashMap<>();
		previous.put("Login", "PASS");
		previous.put("Search", "PASS");
		previous.put("Checkout", "FAIL");
			  

		Map<String, String> current = new HashMap<>();
		current.put("Login", "PASS");
		current.put("Search", "FAIL");
		current.put("Checkout", "FAIL");
		
		List<String> newFailures = findNewFailures(previous, current);
		
		System.out.println(newFailures);
		
	}
	
	private static List<String> findNewFailures(Map<String, String> previous, Map<String, String> current) {
		List<String> newFailures = new ArrayList<>();
		
		 
		for(Map.Entry<String, String> entry : current.entrySet()) {
			String testName = entry.getKey();
			String currentStatus = entry.getValue();
			
			String previousStatus = previous.get(testName);
			
			if("FAIL".equals(currentStatus) && !"FAIL".equals(previousStatus)) {
				newFailures.add(testName);
			}
		}
		
		return newFailures;
	}
}
