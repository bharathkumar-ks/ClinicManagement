package com.wipro.cms.util;

public class AppointmentException extends Exception {
	@Override
	public String toString(){
		return "Invalid appointment details:";
	}
}
