package com.airtribe.meditrack.entity;
public class Patient extends Person implements Cloneable {
    private String address;
    private MedicalRecord medicalRecord;
    public Patient(String id, String name, int age, String phone, String address) {
        super(id, name, age, phone); setAddress(address); this.medicalRecord = new MedicalRecord("");
    }
    private Patient(String id, String name, int age, String phone, String address, MedicalRecord record) {
        super(id, name, age, phone); this.address=address; this.medicalRecord=record;
    }
    public String getAddress() { return address; }
    public void setAddress(String address) { if (address == null) throw new IllegalArgumentException("Address is required"); this.address=address; }
    public MedicalRecord getMedicalRecord() { return medicalRecord; }
    public void setMedicalRecord(MedicalRecord record) { if (record == null) throw new IllegalArgumentException("Medical record is required"); medicalRecord=record; }

    @Override
    public Patient clone() {
        return new Patient(getId(), getName(), getAge(), getPhone(), address, medicalRecord.clone());
    }

    public static class MedicalRecord implements Cloneable {
        private String notes;
        public MedicalRecord(String notes) { this.notes = notes == null ? "" : notes; }
        public String getNotes() { return notes; }
        public void setNotes(String notes) { this.notes=notes; }
        @Override
        public MedicalRecord clone() { return new MedicalRecord(notes); }
    }

    @Override
    public String toString() {
        return "Patient{id='"+getId()+"', name='"+getName()+"', age="+getAge()+", phone='"+getPhone()+"', address='"+address+"'}";
    }
}
