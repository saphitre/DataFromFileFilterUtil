package org.example.validators;

public class InputFilePathValidator {
	
	public static String validateInputFile(String path) {
		if(path.matches("([A-Z]:\\/(.*\\/){0,}.*\\.txt)|(\\/([^\\/]{1,}\\/){0,}[^.\\/\\\\\\|\\?]*\\.txt)")) {
			return path;
		} else if(path.matches("[^\\/]*\\.txt")) {
			path="src/main/resources/input/"+path;
			return path;
		} else if(path.matches("src/main/resources/input/.*\\.txt")){
			return path;
		} else {
			System.out.println("Path to input file " + path + " is incorrect.");
			return null;
		}
	}
}
