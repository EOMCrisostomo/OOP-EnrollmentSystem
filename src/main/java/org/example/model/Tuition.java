package org.example.model;

public class Tuition {
    private int studentId;
    private double totalFee;
    private double amountPaid;

    public Tuition(){}


    public Tuition(int studentId, double totalFee, double amountPaid) {
        this.studentId = studentId;
        this.totalFee = totalFee;
        this.amountPaid = amountPaid;
    }

    public Tuition(int studentId, double totalFee) {
        this.studentId = studentId;
        this.totalFee = totalFee;
    }


    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(double totalFee) {
        this.totalFee = totalFee;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }
    public double getRemainingBalance(){
        return totalFee - amountPaid;
    }
    public boolean isFullyPaid(){
        return getRemainingBalance() <=0;
    }

    @Override
    public String toString() {
        return String.format("TuitionPayment{StudentID =%d, total=%.2f, balance=%.2f}",studentId, totalFee, amountPaid);
    }
}
