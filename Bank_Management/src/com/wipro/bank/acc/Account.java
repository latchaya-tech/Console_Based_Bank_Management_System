package com.wipro.bank.acc;
public abstract class Account {
int tenure;
float principal;
float rateOfInterest;
public void setInterest(int age, String gender) {
	if("Male".equalsIgnoreCase(gender) && age < 60) {
		this.rateOfInterest = 9.8f;
	}else if("Male".equalsIgnoreCase(gender) && age >= 60) {
		this.rateOfInterest = 10.5f;
	}else if("Female".equalsIgnoreCase(gender) && age < 58) {
		this.rateOfInterest = 10.2f;
	}else if("Female".equalsIgnoreCase(gender) && age >= 58){
		this.rateOfInterest = 10.8f;
	}
}
public float calculateMaturityAmount(float totalPrincipleReposited, float maturityInterest) {
	return (float) totalPrincipleReposited + maturityInterest ;
}
public abstract float calculateInterest();
public abstract float calculateAmountDeposited();
}

