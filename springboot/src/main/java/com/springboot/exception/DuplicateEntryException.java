package com.springboot.exception;

public class DuplicateEntryException extends RuntimeException {
	public DuplicateEntryException(String msg) {
		super(msg);
	}
}
