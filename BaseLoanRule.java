package loan_eligibility_decision;

public abstract class BaseLoanRule implements LoanRule{
	public abstract boolean isEligible(Customer c, double loanAmount);
}
