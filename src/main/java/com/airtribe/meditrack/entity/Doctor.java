package com.airtribe.meditrack.entity;

public class Doctor extends Person {
    private Specialization specialization;
    private double consultationFee;
    public Doctor(String id, String name, int age, String phone, Specialization specialization, double consultationFee) {
        super(id, name, age, phone); setSpecialization(specialization); setConsultationFee(consultationFee);
    }
    public Specialization getSpecialization() { return specialization; }
    public void setSpecialization(Specialization specialization) {
        if (specialization == null) throw new IllegalArgumentException("Specialization is required");
        this.specialization = specialization;
    }

    public double getConsultationFee() { return consultationFee; }

    public void setConsultationFee(double fee) {
        if (fee < 0)
            throw new IllegalArgumentException("Fee cannot be negative");
        consultationFee = fee;
    }
    public double generateBill() { return consultationFee; }

    @Override
    public String toString() {
        return "Doctor{id='"+getId()+"', name='"+getName()+"', specialization="+specialization+", fee="+consultationFee+"}";
    }
}
