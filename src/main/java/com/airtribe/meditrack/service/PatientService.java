package com.airtribe.meditrack.service;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.util.*;
import java.util.*;
import java.util.stream.Collectors;
public class PatientService {

    private final DataStore<Patient> patients = new DataStore<Patient>();

    public Patient add(String name,int age,String phone,String address) {
        Patient p=new Patient(IdGenerator.getInstance().next("P"),name,age,phone,address);
        patients.add(p.getId(),p); return p;
    }

    public Patient get(String id) {
        return patients.get(id);
    }

    public Collection<Patient> getAll() {
        return patients.getAll();
    }

    public boolean delete(String id) {
        return patients.remove(id)!=null;
    }

    public List<Patient> searchPatient(String id) {
        Patient p=patients.get(id); return p==null?new ArrayList<Patient>():Arrays.asList(p);
    }

    public List<Patient> searchPatientByName(String name) {
        return patients.getAll().stream().filter(p->p.getName().toLowerCase(Locale.ROOT).contains(name.toLowerCase(Locale.ROOT))).collect(Collectors.toList());
    }

    public List<Patient> searchPatientByAge(int age) {
        return patients.getAll().stream().filter(p->p.getAge()==age).collect(Collectors.toList());
    }

    public void load(Patient p) {
        patients.add(p.getId(),p);
    }
}
