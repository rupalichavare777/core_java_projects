package loan_eligibility_decision;

public class EmploymentRule extends BaseLoanRule{

	@Override
	public boolean isEligible(Customer c, double loanAmount) {
		// TODO Auto-generated method stub
		return c.getEmploymentType().equals("Full_Time");
	}

}
