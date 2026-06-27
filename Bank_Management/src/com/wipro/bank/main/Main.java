package com.wipro.bank.main;
import java.util.Scanner;
import com.wipro.bank.service.BankService;
public class Main {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);
        System.out.print("Enter tenure period (5 or 10): ");
        int tenure = sr.nextInt();
        System.out.print("Enter principal amount (>=500): ");
        float principal = sr.nextFloat();
        System.out.print("Enter your age: ");
        int age = sr.nextInt();
        System.out.print("Enter your gender: ");
        String gender = sr.next();
        BankService service = new BankService();
        service.calculate(principal, tenure, age, gender);
        sr.close();
    }
}