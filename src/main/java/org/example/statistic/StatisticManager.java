package org.example.statistic;

import org.example.Main;

public class StatisticManager {
	
	public static void updateStrings(String line) {
		if(Main.getIsStatisticFull()==null) {
			return;
		} else if(Main.getIsStatisticFull()) {
			FullStatistic.updateStrings(line);
		} else {
			ShortStatistic.updateStrings();
		}
		
	}
	
	public static void updateIntegers(Long value) {
		if(Main.getIsStatisticFull()==null) {
			return;
		} else if(Main.getIsStatisticFull()) {
			FullStatistic.updateIntegers(value);
		} else {
			ShortStatistic.updateIntegers();
		}
	}
	
	public static void updateDoubles(Double value) {
		if(Main.getIsStatisticFull()==null) {
			return;
		} else if(Main.getIsStatisticFull()) {
			FullStatistic.updateDoubles(value);
		} else {
			ShortStatistic.updateDoubles();
		}
	}
	
	public static void showStatistic() {
		if(Main.getIsStatisticFull()==null) {
			System.out.println("Statistic was not collected during execution.");
		} else if(Main.getIsStatisticFull()) {
			FullStatistic.showStatistic();
		} else {
			ShortStatistic.showStatistic();
		}
	}

}
