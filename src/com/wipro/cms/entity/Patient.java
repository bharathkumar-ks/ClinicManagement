package com.wipro.cms.entity;

public class Patient {
	private String patientName;
	private int patientAge;
	private String patientId;
	private String patientContact;
	public Patient(String patientId,String patientName,int patientAge,String patientContact) {
		this.patientId=patientId;
		this.patientName=patientName;
		this.patientAge=patientAge;
		this.patientContact=patientContact;
	}
	public String getPatientName(){
		return patientName;
	}
	public int getPatientAge(){
		return patientAge;
	}
	public String getPatientId(){
		return patientId;
	}
	public String getPatientContact(){
		return patientContact;
	}
}
