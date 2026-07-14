package com.mits.exception;

public class InvalidIdException extends RuntimeException{
	String msg;
	public InvalidIdException(String msg)
	{
		super();
		this.msg=msg;
	}
	
	public String getMessage() {
		return msg;
	}
}
