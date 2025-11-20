package loan_eligibility_decision;

public interface LoanRule {
	boolean isEligible(Customer c, double loanamount);

}
