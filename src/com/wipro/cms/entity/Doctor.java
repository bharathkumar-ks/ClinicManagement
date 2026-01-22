package com.wipro.cms.entity;
import java.util.ArrayList;

public class Doctor {
	private String doctorId;
	private String doctorName;
	private String doctorSpecialization;
	private ArrayList<String>bookedSlots=new ArrayList<>();
	public Doctor(String doctorId,String doctorName,String doctorSpecialization){
		this.doctorId=doctorId;
		this.doctorName=doctorName;
		this.doctorSpecialization=doctorSpecialization;
	}
	public String getdoctorId(){
		return doctorId;
	}
	public String getdoctorName(){
		return doctorName;
	}
	public String getdoctorSpecialization(){
		return doctorSpecialization;
	}
	public ArrayList<String> getBookedSlots() {
        return bookedSlots;
	}
}
