package loan_eligibility_decision;

public class CountryRule extends BaseLoanRule{

	@Override
	public boolean isEligible(Customer c, double loanAmount) {
		// TODO Auto-generated method stub
		return c.getCountry().equals("USA");
	}

}
