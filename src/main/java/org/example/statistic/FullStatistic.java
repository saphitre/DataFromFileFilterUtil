package org.example.statistic;

public class FullStatistic extends ShortStatistic{
	
	private static Long integersSum = 0L;
	
	private static Double doublesSum = 0.0;
	
	private static Double integersAvg = 0.0;
	
	private static Double doublesAvg = 0.0;
	
	private static int stringsMaxLength = 0;
	
	private static int stringsMinLength = Integer.MAX_VALUE;
	
	private static void sum(Long value) {
		integersSum+=value;		
	}
	
	private static void sum(Double value) {
		doublesSum+=value;
	}
	
	private static void avg() {
		if(integersCount!=0)
		integersAvg=(double) (integersSum/integersCount);
		if(doublesCount!=0)
		doublesAvg=doublesSum/doublesCount;
	}
	
	private static void maxString(String line) {
		if(line.length()>stringsMaxLength)
			stringsMaxLength=line.length();
		
	}
	
	private static void minString(String line) {
		if(line.length()<stringsMinLength)
			stringsMinLength=line.length();
		
	}
	
	static void updateStrings(String line) {
		stringsCount++;
		maxString(line);
		minString(line);
	}
	
	static void updateIntegers(Long value) {
		integersCount++;
		sum(value);
		avg();
	}
	
	static void updateDoubles(Double value) {
		doublesCount++;
		sum(value);
		avg();
	}
	
	
	static void showStatistic() { 
		if(stringsCount==0)
			stringsMinLength=0;
		System.out.println("\nFull statistic:\n"
				+ "Count of integers: " + integersCount
				+ "\nSum of integers: " + integersSum
				+ "\nAvg of integers: " + integersAvg
				+ "\n\nCount of doubles: " + doublesCount
				+ "\nSum of doubles: " + doublesSum
				+ "\nAvg of doubles: " + doublesAvg
				+ "\n\nCount of strings: " + stringsCount
				+ "\nMax lenght of string: " + stringsMaxLength
				+ "\nMin lenght of string: " + stringsMinLength);
		
	}
	
	

}
