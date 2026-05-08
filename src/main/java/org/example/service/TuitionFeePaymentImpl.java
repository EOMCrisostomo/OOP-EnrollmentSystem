package org.example.service;

import java.util.ArrayList;
import java.util.List;
import org.example.model.TuitionFeePayment;


public class TuitionFeePaymentImpl implements TuitionFeePayment {
    private final double PRICE_PER_UNIT = 1000;
    private final List<TuitionFeePayment> payments = new ArrayList<>();

    public double calculateFees(int units, double discountRate){
        double total = PRICE_PER_UNIT * units;
        if (discountRate > 0) {
            total = total - (total * discountRate);
        }
        return total;
    }
    public void initializeTuition(int studentId, int units, double discountRate){
        payments.removeif(p -> p.getStudentId() == s.studentId)
    }

    public void makePayment(double amount){
        balance = totalTuition - amount;
    }

    public double getRemainingBalance(){
        return balance;
    }

    public boolean isFullyPaid(){
        return balance == 0;
    }
}
