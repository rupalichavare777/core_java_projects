package loan_eligibility_decision;

public class IncomeRule extends BaseLoanRule{

	@Override
	public boolean isEligible(Customer c, double loanAmount) {
		// TODO Auto-generated method stub
		return c.getIncome()>=loanAmount/2;
	}

}
