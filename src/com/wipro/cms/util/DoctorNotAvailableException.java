package com.wipro.cms.util;

public class DoctorNotAvailableException extends Exception{
	
	@Override
	public String toString(){
		return "Doctor not available for this time slot:";
	}
}
