package com.wipro.cms.entity;

public class Appointment {
	private String appId;
    private String patientId;
    private String doctorId;
    private String appDate;
    private String appTime;
    private double totalFee;
    public Appointment(String appId,String patientId,String doctorId,String appDate,String appTime,double totalFee) {
    	this.appId=appId;
    	this.patientId=patientId;
    	this.doctorId=doctorId;
    	this.appDate=appDate;
    	this.appTime=appTime;
    	this.totalFee=totalFee;
    }
    public String getAppId(){
        return appId;
    }
    public String getPatientId(){
        return patientId;
    }
    public String getAppDate(){
        return appDate;
    }
    public String getDoctorId(){
        return doctorId;
    }
    public String getAppTime(){
        return appTime;
    }
    public double gettotalFee(){
        return totalFee;
    }
}
