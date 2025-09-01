package org.example.exceptions;

public class IncorrectOptionsOrderException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public IncorrectOptionsOrderException(String option){
		super("Order of options is incorrect. Something wrong with option " + option +".");
	}
	
}
