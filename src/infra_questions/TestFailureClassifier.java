package infra_questions;

public class TestFailureClassifier {

	public static String classifyFailure(String error) {
	    if (error == null) return "Unknown Error";
	    
	    String message = error.toLowerCase();

	    if (message.contains("connection timeout") || message.contains("timeout")) {
	        return "Environment";
	    } else if (message.contains("element not found")) {
	        return "UI_Automation";
	    } else if (message.matches(".*http 5\\d{2}.*")) {
	        return "API";
	    } else if (message.contains("invalid test data")) {
	        return "TEST_DATA";
	    } else if (message.contains("database connection")) {
	    	return "DATABASE";
	    }
	    return error; // Fallback to original message
	}
}
