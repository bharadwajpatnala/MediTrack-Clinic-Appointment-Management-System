package com.airtribe.meditrack.entity;
import java.time.LocalDateTime;


public class Appointment implements Cloneable {
    private final String id;
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime dateTime;
    private AppointmentStatus status;
    public Appointment(String id, Patient patient, Doctor doctor, LocalDateTime dateTime)
    {
        if (id == null || patient == null || doctor == null || dateTime == null) throw new IllegalArgumentException("Appointment fields are required");
        this.id=id; this.patient=patient; this.doctor=doctor; this.dateTime=dateTime; this.status=AppointmentStatus.CONFIRMED;
    }

    private Appointment(String id, Patient patient, Doctor doctor, LocalDateTime dateTime, AppointmentStatus status)
    {
        this.id=id; this.patient=patient; this.doctor=doctor; this.dateTime=dateTime; this.status=status;
    }

    public String getId() { return id; }

    public Patient getPatient() { return patient; }

    public Doctor getDoctor() { return doctor; }

    public LocalDateTime getDateTime() { return dateTime; }

    public AppointmentStatus getStatus() { return status; }

    public void setStatus(AppointmentStatus status)
    {
        if (status == null) throw new IllegalArgumentException("Status required");
        this.status=status;
    }

    @Override
    public Appointment clone()
    {
        return new Appointment(id, patient.clone(), doctor, dateTime, status);
    }

    @Override
    public String toString() {
        return "Appointment{id='"+id+"', patient='"+patient.getName()+"', doctor='"+doctor.getName()+"', dateTime="+dateTime+", status="+status+"}";
    }
}
