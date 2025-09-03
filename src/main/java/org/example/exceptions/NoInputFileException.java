package org.example.exceptions;

public class NoInputFileException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public NoInputFileException() {
		super("Execution parameters contain no one input file.");
	}
}
