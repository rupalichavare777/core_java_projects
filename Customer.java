package loan_eligibility_decision;
//Encapsulation
public class Customer {
	private double income;
	private int creditScore;
	private String employmentType;
	private String country;
	public Customer(double income, int creditScore, String employmentType, String country) {
		super();
		this.income = income;
		this.creditScore = creditScore;
		this.employmentType = employmentType;
		this.country = country;
	}
	public double getIncome() {
		return income;
	}
	
	public int getCreditScore() {
		return creditScore;
	}
	
	public String getEmploymentType() {
		return employmentType;
	}
	
	public String getCountry() {
		return country;
	}
	
	

}
