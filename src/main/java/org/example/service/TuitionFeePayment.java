package org.example.service;

public interface TuitionFeePayment {
    double calculateFee(int units, double discountRate);
    boolean makePayment(int studentId, double amount);
    double getRemainingBalance(int studentId);
    void showPaymentStatus(int studentId);
}
