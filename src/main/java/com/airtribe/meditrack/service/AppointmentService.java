package com.airtribe.meditrack.service;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.util.*;
import java.time.LocalDateTime;
import java.util.*;
public class AppointmentService {
    private final DataStore<Appointment> appointments=new DataStore<Appointment>();

    private final PatientService patients; private final DoctorService doctors;

    public AppointmentService(PatientService patients, DoctorService doctors)
    {
        this.patients=patients;
        this.doctors=doctors;
    }

    public Appointment book(String patientId,String doctorId,LocalDateTime dateTime) {
        Patient p=patients.get(patientId); Doctor d=doctors.get(doctorId);
        if (p==null || d==null)
            throw new IllegalArgumentException("Valid patient and doctor IDs are required");
        Appointment a=new Appointment(IdGenerator.getInstance().next("A"),p,d,dateTime); appointments.add(a.getId(),a);
        System.out.println("[Notification] Appointment "+a.getId()+" confirmed for "+p.getName());
        return a;
    }

    public Collection<Appointment> getAll() {
        return appointments.getAll();
    }

    public Appointment get(String id)
    {
        return appointments.get(id);
    }
    public void cancel(String id) {
        Appointment a=appointments.get(id);
        if(a==null)
            throw new AppointmentNotFoundException(id);
        a.setStatus(AppointmentStatus.CANCELLED);
    }

    public void load(Appointment a) {
        appointments.add(a.getId(),a);
    }
}
