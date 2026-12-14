package com.airtribe.meditrack.test;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.*;
public class TestRunner {
    public static void main(String[] args) {

        PatientService patients=new PatientService();
        DoctorService doctors=new DoctorService();

        Patient p=patients.add("Test Patient",30,"9999999999","Hyderabad");

        Doctor d=doctors.add("Test Doctor",40,"8888888888",Specialization.GENERAL,500);

        if(patients.get(p.getId())==null || doctors.get(d.getId())==null)
            throw new AssertionError("CRUD add/get failed");
        Patient copy=p.clone(); copy.getMedicalRecord().setNotes("copy only");

        if(!p.getMedicalRecord().getNotes().isEmpty())
            throw new AssertionError("Deep clone failed");

        Bill bill=new Bill("B1",p,d,d.generateBill());
        if(Math.abs(bill.calculateAmount()-525.0)>0.001)
            throw new AssertionError("Tax calculation failed");

        System.out.println("All MediTrack manual tests passed.");
    }
}
