package com.wipro.bank.acc;

public class RDAccount extends Account {
    public RDAccount(int tenure, float principal) {
        this.tenure = tenure;
        this.principal = principal;
    }
    @Override
    public float calculateInterest() {
        float p = principal;
        float r = rateOfInterest / 100;
        int n = 4;
        float t = tenure;
        float amount = (float) (p * Math.pow((1 + r / n), n * t));
        return amount - p;    
    }
    @Override
    public float calculateAmountDeposited() {
        return principal * tenure * 12;
    }
}