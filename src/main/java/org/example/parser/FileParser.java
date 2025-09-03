package org.example.parser;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.example.Main;
import org.example.statistic.StatisticManager;

public class FileParser {
	
	private String inputFilePath;
	
	public FileParser(String inputFilePath) {
		this.inputFilePath=inputFilePath;
	}
	
	public static void cleanResult() {
		if(Main.isAppendModeOn()) {
			 File directory = new File(Main.getOutputDirectory());
			 String[] outputDirectoryFiles = directory.list();
			 for(int i=0;i<outputDirectoryFiles.length;i++) {
				 if(outputDirectoryFiles[i].matches(".*(integers|strings|doubles)\\.txt")) {
				 try {
					Files.delete(Path.of(Main.getOutputDirectory()+outputDirectoryFiles[i]));
					System.out.println("Result file "+outputDirectoryFiles[i] +" deleted.");
				} catch (IOException e) {
					e.printStackTrace();
				}
			 }
		}
	}
	}
	
	public void readFromFile() throws IOException{
		BufferedReader bufferedReader = new BufferedReader(new FileReader(inputFilePath));
		String line = bufferedReader.readLine();
		while(line != null) {
			filterData(line);
			line=bufferedReader.readLine();
		}
		bufferedReader.close();
	}
	
	private void filterData(String line) {
		String outputFilePath = Main.getOutputDirectory()+Main.getOutputFilePrefix();
		if(line.matches("0|[-]{0,1}[1-9][0-9]*") & isInteger(line)) {
			outputFilePath+="integers.txt";
			StatisticManager.updateIntegers(Long.parseLong(line));
		} else if (line.matches("0|[-]{0,1}[1-9][0-9]*\\.[0-9]*") & isDouble(line)) {
			outputFilePath+="doubles.txt";
			StatisticManager.updateDoubles(Double.parseDouble(line));
		} else {
			outputFilePath+="strings.txt";
			StatisticManager.updateStrings(line);
		}
		createFileIfNotExists(outputFilePath);
		writeInFile(outputFilePath,line);
		
	}
	
	private boolean isInteger(String line) {
		try {
			Long value=Long.parseLong(line);
			return true;
		}
		catch(NumberFormatException e) {
			
		}
		return false;
	}
	
	private boolean isDouble(String line) {
		try {
			Double value=Double.parseDouble(line);
			return true;
		}
		catch(NumberFormatException e) {
			
		}
		return false;
	}
	private void createFileIfNotExists(String filePath) {
		Path path = Paths.get(filePath);
		try {
            if (!Files.exists(path)) {
                Files.createFile(path);
                System.out.println("File created: " + path.getFileName());
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
	}
	
	public void writeInFile(String filePath, String value) {
		try {
			BufferedWriter bufferedWriter= new BufferedWriter(new FileWriter(filePath,true));
			bufferedWriter.write(value + "\n");
			bufferedWriter.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
}
