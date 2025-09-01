package org.example.exceptions;

public class IncorrectExecutionOptionException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public IncorrectExecutionOptionException(String option){
		super("Incorrect option "+option+". Program was executed with incorrect option.");
	}
}
