package org.example.service;

import java.util.ArrayList;
import java.util.List;
import org.example.model.Tuition;


public class TuitionFeePaymentImpl implements TuitionFeePayment {
    private static final double PRICE_PER_UNIT = 1000;
    private final List<Tuition> payments = new ArrayList<>();

    @Override
    public double calculateFee(int units, double discountRate) {
        double total = PRICE_PER_UNIT * units;
        if (discountRate > 0) {
            total = total - (total * discountRate);
        }
        return total;
    }

    public void initializeTuition(int studentId, int units, double discountRate) {
        payments.removeIf(p -> p.getStudentId() == studentId);
        double totalFee = calculateFee(units, discountRate);
        Tuition payment = new Tuition(studentId, totalFee);
        payments.add(payment);
        System.out.println("Student ID:" + studentId + "\nTotal Fee: PHP" + totalFee);
    }

    @Override
    public double getRemainingBalance(int studentId) {
        Tuition payment = findByStudentId(studentId);
        if (payment == null){
            System.out.println("No Tuition Record For Student [" + studentId + "]");
            return 0;
        }
        double balance = payment.getRemainingBalance();
        System.out.println("Remaining balance for Student [" + studentId + "]: PHP" + balance);
        return balance;
    }

    @Override
    public boolean makePayment(int studentId, double amount) {
        Tuition payment = findByStudentId(studentId);
        if (payment == null) {
            System.out.println("No Tuition record for Student: " + studentId);
            return false;
        }
        if (amount <= 0) {
            System.out.println("Payment Amount must be greater than 0");
            return false;
        }
        if (amount > payment.getRemainingBalance()){
            System.out.println("Payment Amount is greater than Student Balance");
            return false;
        }
        payment.setAmountPaid(payment.getAmountPaid() + amount);
        System.out.println("Paid: PHP " + amount + "\nRemaining balance: " + payment.getRemainingBalance());
        if (payment.isFullyPaid()) {
            System.out.println("Account is Fully Paid");
        }
        return true;
    }
    @Override
    public void showPaymentStatus(int studentId) {
        Tuition payment = findByStudentId(studentId);
        if(payment == null) {
            System.out.println("No tuition record for Student: " + studentId);
            return;
        }
        System.out.println("--- Tuition Status for Student ID " + studentId + " ---");
        System.out.printf("Total Fee\t : PHP %.2f%n", payment.getTotalFee());
        System.out.printf("Amount Paid\t : PHP %.2f%n", payment.getAmountPaid());
        System.out.printf("Balance\t : PHP %.2f%n", payment.getRemainingBalance());
        System.out.println("Status\t : " + (payment.isFullyPaid() ? "FULLY PAID" : "BALANCE DUE"));
    }

    private Tuition findByStudentId(int studentId) {
        for (Tuition p : payments) {
            if (p.getStudentId() == studentId) return p;
        }
        return null;
    }
}

