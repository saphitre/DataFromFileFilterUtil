package org.example;

import java.io.IOException;

import org.example.exceptions.IncompatibleOptionsInInputException;
import org.example.exceptions.IncorrectExecutionOptionException;
import org.example.exceptions.IncorrectOptionsOrderException;
import org.example.exceptions.NoInputFileException;
import org.example.parser.FileParser;
import org.example.statistic.StatisticManager;
import org.example.validators.InputFilePathValidator;
import org.example.validators.OutputDirectoryValidator;
import org.example.validators.PrefixValidator;


public class Main {
	
	private static String outputFilePrefix="";
	
	private static Boolean isStatisticFull=null;
	
	private static boolean isAppendModeOn = false;
	
	private static String outputDirectory = "src/main/resources/output/";

	
	public static void main(String[] args) {
		System.out.println("Execution start...");
		String[] inputFiles = null;
		int index=initOptions(args);
		
		if(index==-1) {
			throw new NoInputFileException();
		} else {
			inputFiles=initFileList(index,args);
		}
	
		FileParser.cleanResult();
		
		for(String fileName : inputFiles) {
			FileParser fp= new FileParser(fileName);
			try {
				fp.readFromFile();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		StatisticManager.showStatistic();
		System.out.println("Execution finished.");
		

	}
	
	private static int initOptions(String[] args){
		int statisticOptionsCounter = 0;
		for(int i=0;i<args.length;i++) {
			switch(args[i]) {
			case "-h":
			case "--help":
				System.out.println("Instruction:\n"
						+ "Command has view: java FilterDateFromFileUtil.java [option] (<value>) <input-file>\n\n"
						+ "Options:\n"
						+ "-h --help Show instruction\n"
						+ "-o --output <file_path> Path to directory with result files\n"
						+ "-p --prefix <prefix> Add prefix to filename\n"
						+ "-a --append Clean not result files before execution\n"
						+ "-s --short Show short statistic\n"
						+ "-f --full Show full statistic\n\n"
						+ "Example: java FilterDateFromFileUtil.java -p result_ -a input.txt");
				System.exit(0);
			case "-o":
			case "--output":
				i++;
				args[i]=OutputDirectoryValidator.correctOutputDirectory(args[i]);
				if(OutputDirectoryValidator.isOutputDirectoryValid(args[i])) outputDirectory=args[i];
				break;
			case "-p":
			case "--prefix":
				if(PrefixValidator.isPrefixValid(args[++i]))
				outputFilePrefix=args[i];
				break;
			case "-a":
				isAppendModeOn=true;
				break;
			case "-s":
			case "-short":
				if(statisticOptionsCounter>0) throw new IncompatibleOptionsInInputException();
				isStatisticFull=false;
				statisticOptionsCounter++;
				break;
			case "-f":
			case "--full":
				if(statisticOptionsCounter>0) throw new IncompatibleOptionsInInputException();
				isStatisticFull=true;
				statisticOptionsCounter++;
				break;
			default:
				if(!args[i].matches(".*\\.txt")) {
					System.out.println("For help start with option -h or --help");
					throw new IncorrectExecutionOptionException(args[i]);
				}
				else {
					return i;
					
				}
			}
		}
		return -1;
	}
	
	public static String[] initFileList(int index, String[] args) {
		
		String[] fileNames=new String[args.length-index];
		for(int i=index;i<args.length;i++) {
			String path =InputFilePathValidator.validateInputFile(args[i]);
			if(path !=null) {
			fileNames[i-(args.length-fileNames.length)]=path;
			} 
			else {
				throw new IncorrectOptionsOrderException(args[i]);
			}
		}
		return fileNames;
	}

	public static String getOutputFilePrefix() {
		return outputFilePrefix;
	}

	public static Boolean getIsStatisticFull() {
		return isStatisticFull;
	}

	public static boolean isAppendModeOn() {
		return isAppendModeOn;
	}

	public static String getOutputDirectory() {
		return outputDirectory;
	}
}
