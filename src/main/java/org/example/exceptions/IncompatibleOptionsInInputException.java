package org.example.exceptions;

public class IncompatibleOptionsInInputException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public IncompatibleOptionsInInputException() {
		super("Input contains incompatible options.");
	}

}
