package com.wipro.bank.service;
import com.wipro.bank.exception.BankValidationException;
import com.wipro.bank.acc.RDAccount;
public class BankService {
    public boolean validateData(float principal, int tenure, int age, String gender) {
        try {
            if (principal >= 500f
                    && (tenure == 5 || tenure == 10)
                    && ("Male".equalsIgnoreCase(gender) || "Female".equalsIgnoreCase(gender))
                    && (age >= 1 && age <= 100)) {
                return true;
            } else {
                throw new BankValidationException("Invalid Input Data!!");
            }
        } catch (BankValidationException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    
    public void calculate(float principal, int tenure, int age, String gender) {
        if (!validateData(principal, tenure, age, gender)) {
            return;
        }
        RDAccount account = new RDAccount(tenure, principal);
        account.setInterest(age, gender);
        float totalDeposit = account.calculateAmountDeposited();
        float interest = account.calculateInterest();
        float maturity = account.calculateMaturityAmount(totalDeposit, interest);
        System.out.println("Total Amount Deposited : " + totalDeposit);
        System.out.println("Interest Earned        : " + interest);
        System.out.println("Maturity Amount        : " + maturity);
    }
}

