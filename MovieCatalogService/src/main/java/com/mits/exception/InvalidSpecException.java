package com.mits.exception;

public class InvalidSpecException extends RuntimeException{
	String msg;
	public InvalidSpecException(String msg)
	{
		super();
		this.msg=msg;
	}
	
	public String getMessage() {
		return msg;
	}
}
