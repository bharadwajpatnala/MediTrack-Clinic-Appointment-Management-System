package com.airtribe.meditrack.util;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

public final class PersistenceService {

    private PersistenceService() {

    }

    public static void save(PatientService ps, DoctorService ds, AppointmentService as) throws IOException {
        List<String> doctors=new ArrayList<String>();
        for(Doctor d:ds.getAll()) doctors.add(join(d.getId(),d.getName(),String.valueOf(d.getAge()),d.getPhone(),d.getSpecialization().name(),String.valueOf(d.getConsultationFee())));
        CSVUtil.write("data/doctors.csv",doctors);
        List<String> patients=new ArrayList<String>();
        for(Patient p:ps.getAll()) patients.add(join(p.getId(),p.getName(),String.valueOf(p.getAge()),p.getPhone(),p.getAddress(),p.getMedicalRecord().getNotes()));
        CSVUtil.write("data/patients.csv",patients);
        List<String> appointments=new ArrayList<String>();
        for(Appointment a:as.getAll()) appointments.add(join(a.getId(),a.getPatient().getId(),a.getDoctor().getId(),a.getDateTime().toString(),a.getStatus().name()));
        CSVUtil.write("data/appointments.csv",appointments);
    }

    public static void load(PatientService ps, DoctorService ds, AppointmentService as) throws IOException {
        for(String[] r:CSVUtil.read("data/doctors.csv")) if(r.length>=6) ds.load(new Doctor(r[0],r[1],Integer.parseInt(r[2]),r[3],Specialization.valueOf(r[4]),Double.parseDouble(r[5])));
        for(String[] r:CSVUtil.read("data/patients.csv")) if(r.length>=5) { Patient p=new Patient(r[0],r[1],Integer.parseInt(r[2]),r[3],r[4]); if(r.length>5)p.getMedicalRecord().setNotes(r[5]); ps.load(p); }
        for(String[] r:CSVUtil.read("data/appointments.csv")) if(r.length>=5) {
            Patient p=ps.get(r[1]); Doctor d=ds.get(r[2]);
            if(p!=null && d!=null) { Appointment a=new Appointment(r[0],p,d,LocalDateTime.parse(r[3])); a.setStatus(AppointmentStatus.valueOf(r[4])); as.load(a); }
        }
    }
    private static String join(String... values) {
        StringBuilder b=new StringBuilder();
        for(int i=0;i<values.length;i++)
        {
            if(i>0)b.append(',');b.append(CSVUtil.clean(values[i]));
        }
        return b.toString();
    }
}
