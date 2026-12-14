package com.airtribe.meditrack.interfaces;
public interface Payable {
    double calculateAmount();
    default String paymentMessage() {
        return "Payment is due at the clinic.";
    }
}
