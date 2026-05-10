package org.example.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TuitionFeePaymentImplTest {

    private TuitionFeePaymentImpl tuition;

    @BeforeEach
    void setUp() {
        tuition = new TuitionFeePaymentImpl();
    }

    @Test
    void calculateFee_noTuitionDiscount() {
        double fee = tuition.calculateFee(3, 0.00);
        assertEquals(3000, fee, 0.001);
    }
    @Test
    void calculateFee_withTuitionDiscount() {
        double fee = tuition.calculateFee(3, 0.10);
        assertEquals(2700, fee, 0.001);
    }

    @Test
    void initializeTuition_newStudentCreatesNewRecord() {
        tuition.initializeTuition(1001, 26, 0.0);
        assertEquals(26000, tuition.getRemainingBalance(1001),0.001);
    }
    @Test
    void initializeTuition_newStudentCreatesNewRecordwDiscount() {
        tuition.initializeTuition(1001, 26, 0.20);
        assertEquals(20800, tuition.getRemainingBalance(1001),0.001);
    }

    @Test
    void getRemainingBalance_NotPaid() {
        tuition.initializeTuition(1001, 26, 0.00);
        assertEquals(26000, tuition.getRemainingBalance(1001), 0.001);
    }

    @Test
    void getRemainingBalance_DownPayment() {
        tuition.initializeTuition(1001, 26, 0.00);
        tuition.makePayment(1001, 20000);
        assertEquals(6000, tuition.getRemainingBalance(1001), 0.001);
    }

    @Test
    void getRemainingBalance_FullyPaid() {
        tuition.initializeTuition(1001, 26, 0.00);
        tuition.makePayment(1001, 26000);
        assertEquals(0, tuition.getRemainingBalance(1001), 0.001);
    }

    @Test
    void makePayment_negativeAmount(){
        tuition.initializeTuition(1001, 26, 0.00);
        boolean result = tuition.makePayment(1001, -2000);
        assertFalse(result);
        assertEquals(26000, tuition.getRemainingBalance(1001), 0.001);
    }
    @Test
    void makePayment_AmountAccumulation(){
        tuition.initializeTuition(1001, 26, 0.00);
        tuition.makePayment(1001, 1000);
        tuition.makePayment(1001, 1000);
        tuition.makePayment(1001, 1000);
        assertEquals(23000, tuition.getRemainingBalance(1001), 0.001);
    }

    @Test
    void makePayment_OverPayment(){
        tuition.initializeTuition(1001, 26, 0.00);
        boolean result = tuition.makePayment(1001, 27000);
        assertFalse(result);
        assertEquals(26000, tuition.getRemainingBalance(1001), 0.001);
    }

    @Test
    void showPaymentStatus() {
    }
}