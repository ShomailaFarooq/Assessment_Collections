package com.demo.exceptions;

public class PizzaAlreadyExistsException extends Exception {

	public PizzaAlreadyExistsException() {
		super();
		
	}

	public PizzaAlreadyExistsException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}

	public PizzaAlreadyExistsException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public PizzaAlreadyExistsException(String message) {
		super(message);
		
	}

	public PizzaAlreadyExistsException(Throwable cause) {
		super(cause);
		
	}
	

}
