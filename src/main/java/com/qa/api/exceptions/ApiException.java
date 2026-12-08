package com.qa.api.exceptions;

public class ApiException extends RuntimeException{
	
	public ApiException(String message) {
		super(message);
	}
}
