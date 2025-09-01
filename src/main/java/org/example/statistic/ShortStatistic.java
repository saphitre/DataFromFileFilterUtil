package org.example.statistic;

public class ShortStatistic {
	
	protected static int integersCount = 0;
	
	protected static int doublesCount = 0;
	
	protected static int stringsCount = 0;
	
	static void updateStrings() {
		stringsCount++;
	}
	
	static void updateIntegers() {
		integersCount++;
	}
	
	static void updateDoubles() {
		doublesCount++;
	}
	
	static void showStatistic() {
		System.out.println("\nShort statistic:\n"
				+ "Count of integers: " +integersCount
				+"\nCount of doubles: "+ doublesCount
				+"\nCount of strings: "+ stringsCount);
		}
	

}
