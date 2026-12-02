package infra_questions;
/**
 * Read environment variables and configure test execution
 * Configure the automation framework for QA, staging or production environments.
 */
public class TestConfig {

	public static String getEnvironment() {
		return System.getenv().getOrDefault("TEST_ENV", "QA");
	}
	
	public static String getBaseURL() {
		String env = getEnvironment();
		
		switch (env.toUpperCase()) {
		case "QA":
			return "https://qa.example.com";
		case "STAGE":
			return "https://stage.example.com";
		case "PROD":
			return "https://prod.example.com";
		default:
			throw new IllegalArgumentException("Invalid environment: " + env);
		}
	}
	
	public static void main(String[] args) {
		System.out.println(getEnvironment());
		System.err.println(getBaseURL());
	}
}
