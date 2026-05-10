package org.example.service;

public interface TuitionFeePayment {
    double calculateFee(int units, double discountRate);
    boolean makePayment(int studentId, double amount);
    void initializeTuition(int studentId, int units, double discountRate);
    double getRemainingBalance(int studentId);
    void showPaymentStatus(int studentId);
}
