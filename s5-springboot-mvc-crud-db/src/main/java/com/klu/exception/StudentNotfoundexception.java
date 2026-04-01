package com.klu.exception;

public class StudentNotfoundexception extends RuntimeException
{

	private static final long serialVersionUID = 1L;
	public StudentNotfoundexception(String msg) {
		super(msg);
	}

}
