package org.example.validators;

public class OutputDirectoryValidator {
	
	public static boolean isOutputDirectoryValid(String outputDirectory) {
			if(outputDirectory.matches("([A-Z]:\\/(.*\\/){0,}.*\\.txt)|(\\/([^\\/]{1,}\\/){0,}[^.\\/\\\\\\|\\?]*\\.txt)")) {
				return true;
				}
			else
				System.out.println("Output directory must have format /(.../)...(.../) or [A-Z]:\\(..\\)...(..\\)\n"
						+ "Example: C:\\Users\\user\\ or /home/root/\n\n"
						+ "Result will be written in standart directory.");
			return false;
	}
	
	public static String correctOutputDirectory(String outputDirectory) {
		if(outputDirectory.lastIndexOf("/")!=(outputDirectory.length()-1)) {
			return (outputDirectory+"/");
		}
		return outputDirectory;
	}

}
