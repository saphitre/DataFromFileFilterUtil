package org.example.validators;

public class PrefixValidator {
	
	public static boolean isPrefixValid(String prefix) {
		if(prefix.matches("^[^\\\\\\/\"<>?:|]*$")) {
			return true;
		} else 
			System.out.println("Prefix must not contain next symbols \\\\/?\":<>|\n"
					+ "Result will be written without prefix");
		return false;
	}
}
