package com.demo.exceptions;

public class NoPizzaFoundException extends Exception{

	public NoPizzaFoundException() {
		super();
		
	}

	public NoPizzaFoundException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}

	public NoPizzaFoundException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public NoPizzaFoundException(String message) {
		super(message);
		
	}

	public NoPizzaFoundException(Throwable cause) {
		super(cause);
		
	}
	

}
