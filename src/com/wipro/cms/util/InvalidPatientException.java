package com.wipro.cms.util;

public class InvalidPatientException extends Exception {
	@Override
	public String toString(){
		return "invalid patient Details:";
	}
}
