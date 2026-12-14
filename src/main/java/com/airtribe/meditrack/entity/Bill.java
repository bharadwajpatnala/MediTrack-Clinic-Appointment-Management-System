package com.airtribe.meditrack.entity;
import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.interfaces.Payable;

public class Bill implements Payable {
    private final String id;
    private final Patient patient;
    private final Doctor doctor;
    private final double consultationFee;
    public Bill(String id, Patient patient, Doctor doctor, double consultationFee) {
        this.id=id; this.patient=patient; this.doctor=doctor; this.consultationFee=consultationFee;
    }

    public String getId() { return id; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public double getConsultationFee() { return consultationFee; }
    public double getTax() { return consultationFee * Constants.TAX_RATE; }

    @Override
    public double calculateAmount()
    {
        return consultationFee + getTax();
    }
    public BillSummary summary() {
        return new BillSummary(id, patient.getName(), doctor.getName(), consultationFee, getTax(), calculateAmount());
    }
}
