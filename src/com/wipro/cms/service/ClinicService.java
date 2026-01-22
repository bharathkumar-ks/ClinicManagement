package com.wipro.cms.service;
import java.util.ArrayList;
import java.util.UUID;
import com.wipro.cms.entity.*;
import com.wipro.cms.util.*;
public class ClinicService {
    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private ArrayList<Appointment> appointments;
    public ClinicService(ArrayList<Patient> patients,ArrayList<Doctor> doctors,ArrayList<Appointment> appointments) {
        this.patients = patients;
        this.doctors = doctors;
        this.appointments = appointments;
    }
    public boolean validatePatient(String patientId) 
    		throws InvalidPatientException {
        for (Patient p : patients) {
            if (p.getPatientId().equals(patientId)) {
                return true;
            }
        }throw new InvalidPatientException();
    }
 
    public boolean checkDoctorAvailability(String doctorId, String dateTime)
            throws DoctorNotAvailableException {
        for (Doctor d : doctors) {
            if (d.getdoctorId().equals(doctorId)) {
                if (!d.getBookedSlots().contains(dateTime)) {
                    return true;
                }
            }
        }
        throw new DoctorNotAvailableException();
    }
    
    public Appointment bookAppointment(String patientId, String doctorId, String date, String time) throws Exception {

        validatePatient(patientId);

        String slot = date + " " + time;
        checkDoctorAvailability(doctorId, slot);

        String appointmentId = UUID.randomUUID().toString();
        double fee = 500.0;

        Appointment appointment = new Appointment(appointmentId,patientId,doctorId,date,time,fee);
        appointments.add(appointment);

        for (Doctor doctor : doctors) {
            if (doctor.getdoctorId().equals(doctorId)) {
             doctor.getBookedSlots().add(slot);
                break;
            }
        }return appointment;
    }
    public void printAppointmentsByPatient(String patientId) {
        for (Appointment appointment : appointments) {
            if (appointment.getPatientId().equals(patientId)) {
                System.out.println(appointment.getAppId() + 
                		"Doctor: " + appointment.getDoctorId()+ 
                		",Date: " + appointment.getAppDate()+ 
                		",Time: " + appointment.getAppTime()+ 
                		",Fee: " + appointment.gettotalFee());}
        }
    }
    
    public void cancelAppointment(String appointmentId) throws AppointmentException {
        Appointment found = null;
        for (Appointment appointment : appointments) {
            if (appointment.getAppId().equals(appointmentId)) {
                found = appointment;
                break;
            }
        }
        
        if (found == null) {
            throw new AppointmentException();
        }
        String dateTime = found.getAppDate() + " " + found.getAppTime();
        for (Doctor doctor : doctors) {
            if (doctor.getdoctorId().equals(found.getDoctorId())) {
                doctor.getBookedSlots().remove(dateTime);
            }
        }
        appointments.remove(found);
    }
}