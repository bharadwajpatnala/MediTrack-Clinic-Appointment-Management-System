package com.airtribe.meditrack.entity;

public final class BillSummary {
    private final String billId, patientName, doctorName;
    private final double fee, tax, total;
    public BillSummary(String billId, String patientName, String doctorName, double fee, double tax, double total) {
        this.billId=billId; this.patientName=patientName; this.doctorName=doctorName; this.fee=fee; this.tax=tax; this.total=total;
    }
    public String getBillId() { return billId; }
    public String getPatientName() { return patientName; }
    public String getDoctorName() { return doctorName; }
    public double getFee() { return fee; }
    public double getTax() { return tax; }
    public double getTotal() { return total; }

    @Override
    public String toString() { return "Bill "+billId+" | Patient: "+patientName+" | Doctor: "+doctorName+" | Fee: "+fee+" | Tax: "+tax+" | Total: "+total; }
}
