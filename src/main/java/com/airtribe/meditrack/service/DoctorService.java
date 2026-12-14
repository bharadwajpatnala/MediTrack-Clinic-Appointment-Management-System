package com.airtribe.meditrack.service;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.util.*;
import java.util.*;
import java.util.stream.Collectors;
public class DoctorService {

    private final DataStore<Doctor> doctors = new DataStore<Doctor>();

    public Doctor add(String name,int age,String phone,Specialization spec,double fee) {
        Doctor d=new Doctor(IdGenerator.getInstance().next("D"),name,age,phone,spec,fee);
        doctors.add(d.getId(),d);
        return d;
    }

    public Doctor get(String id) {
        return doctors.get(id);
    }

    public Collection<Doctor> getAll() {
        return doctors.getAll();
    }

    public boolean delete(String id) {
        return doctors.remove(id)!=null;
    }

    public List<Doctor> search(String keyword) {
        String k=keyword.toLowerCase(Locale.ROOT);
        return doctors.getAll().stream().filter(d->d.getName().toLowerCase(Locale.ROOT).contains(k) || d.getSpecialization().name().toLowerCase(Locale.ROOT).contains(k)).collect(Collectors.toList());
    }

    public double averageFee() {
        return doctors.getAll().stream().mapToDouble(Doctor::getConsultationFee).average().orElse(0);
    }

    public void load(Doctor d) {
        doctors.add(d.getId(),d);
    }
}
